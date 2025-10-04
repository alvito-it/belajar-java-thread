package alvito.game.store.thread;

import org.junit.jupiter.api.Test;

import java.util.concurrent.*;

public class ReactiveStreamTest {
    @Test
    void publish() throws InterruptedException {
        SubmissionPublisher<String> publisher = new SubmissionPublisher<>();
        PrintSubscriber subscriber1 = new PrintSubscriber("A", 1000);
        PrintSubscriber subscriber2 = new PrintSubscriber("B", 500);
        publisher.subscribe(subscriber1);
        publisher.subscribe(subscriber2);

        ExecutorService executorService = Executors.newFixedThreadPool(10);
        executorService.execute(() -> {
            for (int i = 1; i <= 100 ; i++) {
                try {
                    Thread.sleep(2000);
                    publisher.submit("Data-" + i);
                    System.out.println(Thread.currentThread().getName() + ": Send Data-" + i);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        executorService.shutdown();
        executorService.awaitTermination(1, TimeUnit.DAYS);

        Thread.sleep(100 * 1000);
    }

    @Test
    void buffer() throws InterruptedException {
        SubmissionPublisher<String> publisher = new SubmissionPublisher<>(Executors.newWorkStealingPool(), 10);
        PrintSubscriber subscriber1 = new PrintSubscriber("A", 1000);
        PrintSubscriber subscriber2 = new PrintSubscriber("B", 500);
        publisher.subscribe(subscriber1);
        publisher.subscribe(subscriber2);

        ExecutorService executorService = Executors.newFixedThreadPool(10);
        executorService.execute(() -> {
            for (int i = 1; i <= 1000 ; i++) {
                publisher.submit("Data-" + i);
                System.out.println(Thread.currentThread().getName() + ": Send Data-" + i);
            }
        });

        executorService.shutdown();
        executorService.awaitTermination(1, TimeUnit.DAYS);

        Thread.sleep(100 * 1000);
    }

    @Test
    void processor() throws InterruptedException {
        SubmissionPublisher<String> publisher = new SubmissionPublisher<>(Executors.newWorkStealingPool(), 5);

        HelloProcessor processor = new HelloProcessor();
        publisher.subscribe(processor);

        PrintSubscriber subscriber = new PrintSubscriber("A", 1000);
        processor.subscribe(subscriber);

        ExecutorService executorService = Executors.newFixedThreadPool(10);
        executorService.execute(() -> {
            for (int i = 1; i <= 100; i++) {
                publisher.submit("Data-" + i);
                System.out.println(Thread.currentThread().getName() + ": Send Data-" + i);
            }
        });

        executorService.shutdown();
        executorService.awaitTermination(1, TimeUnit.DAYS);

        Thread.sleep(100 * 1000);
    }

    public static class PrintSubscriber implements Flow.Subscriber<String> {

        private Flow.Subscription subscription;

        private String name;

        private long sleep;

        public PrintSubscriber(String name, long sleep) {
            this.name = name;
            this.sleep = sleep;
        }

        @Override
        public void onSubscribe(Flow.Subscription subscription) {
            this.subscription = subscription;
            this.subscription.request(1);
        }

        @Override
        public void onNext(String item) {
            try {
                Thread.sleep(sleep);
                System.out.println(Thread.currentThread().getName() + ": " + name + ": " + item);
                this.subscription.request(1);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        @Override
        public void onError(Throwable throwable) {
            throwable.printStackTrace();
        }

        @Override
        public void onComplete() {
            System.out.println(Thread.currentThread().getName() + ": DONE");
        }
    }

    public static class HelloProcessor extends SubmissionPublisher<String> implements Flow.Processor<String, String> {
        private Flow.Subscription subscription;

        @Override
        public void onSubscribe(Flow.Subscription subscription) {
            this.subscription = subscription;
            this.subscription.request(1);
        }

        @Override
        public void onNext(String item) {
            String value = "Hello " + item;
            submit(value);
            this.subscription.request(1);
        }

        @Override
        public void onError(Throwable throwable) {
            throwable.printStackTrace();
        }

        @Override
        public void onComplete() {
            close();
        }
    }
}

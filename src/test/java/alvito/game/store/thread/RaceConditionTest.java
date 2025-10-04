package alvito.game.store.thread;

import org.junit.jupiter.api.Test;

public class RaceConditionTest {
    @Test
    void counterTest() {
        Counter counter = new Counter();

        Runnable runnable = () -> {
            for (int i = 0; i < 1_000_000; i++) {
                counter.increment();
            }
        };

        runnable.run();
        runnable.run();
        runnable.run();

        System.out.println(counter.getValue());
    }

    @Test
    void counterParallelTest() throws InterruptedException {
        Counter counter = new Counter();

        Runnable runnable = () -> {
            for (int i = 0; i < 1_000_000; i++) {
                counter.increment();
            }
        };

        Thread thread1 = new Thread(runnable);
        Thread thread2 = new Thread(runnable);
        Thread thread3 = new Thread(runnable);

        thread1.start();
        thread2.start();
        thread3.start();

        thread1.join();
        thread2.join();
        thread3.join();

        System.out.println(counter.getValue());
    }

    @Test
    void bookParallelTest() throws InterruptedException {
        Book book = new Book();

        Runnable runnable = () -> book.borrow(Thread.currentThread().getName());

        Thread thread1 = new Thread(runnable, "Alvito");
        Thread thread2 = new Thread(runnable, "Budi");
        Thread thread3 = new Thread(runnable, "Joko");

        thread1.start();
        thread2.start();
        thread3.start();

        thread1.join();
        thread2.join();
        thread3.join();

        System.out.println(book.getBorrowed());
    }
}

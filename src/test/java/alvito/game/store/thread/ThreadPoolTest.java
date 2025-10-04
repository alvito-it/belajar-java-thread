package alvito.game.store.thread;

import org.junit.jupiter.api.Test;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class ThreadPoolTest {
    @Test
    void create() {
        int minThread = 10;
        int maxThread = 100;
        int alive = 1;
        TimeUnit timeUnit = TimeUnit.MINUTES;

        ArrayBlockingQueue<Runnable> queue = new ArrayBlockingQueue<>(100);

        ThreadPoolExecutor threadPool = new ThreadPoolExecutor(minThread, maxThread, alive, timeUnit, queue);
    }

    @Test
    void executeRunnable() throws InterruptedException {
        int minThread = 10;
        int maxThread = 100;
        int alive = 1;
        TimeUnit timeUnit = TimeUnit.MINUTES;

        ArrayBlockingQueue<Runnable> queue = new ArrayBlockingQueue<>(100);

        ThreadPoolExecutor executor = new ThreadPoolExecutor(minThread, maxThread, alive, timeUnit, queue);

        executor.execute(() -> {
            try {
                Thread.sleep(5000);
                System.out.println("Runnable from thread: " + Thread.currentThread().getName());
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        Thread.sleep(6000);
    }

    @Test
    void shutdown() throws InterruptedException {
        int minThread = 10;
        int maxThread = 100;
        int alive = 1;
        TimeUnit timeUnit = TimeUnit.MINUTES;

        ArrayBlockingQueue<Runnable> queue = new ArrayBlockingQueue<>(1000);

        ThreadPoolExecutor executor = new ThreadPoolExecutor(minThread, maxThread, alive, timeUnit, queue);

        for (int i = 0; i < 1000; i++) {
            final int task = i;
            Runnable runnable = () -> {
                try {
                    Thread.sleep(1000);
                    System.out.println("Task" + task + " from thread: " + Thread.currentThread().getName());
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            };
            executor.execute(runnable);
        }

//        executor.shutdown();
//        executor.shutdownNow();
        executor.awaitTermination(1, TimeUnit.DAYS);
    }

    @Test
    void rejected() throws InterruptedException {
        int minThread = 10;
        int maxThread = 100;
        int alive = 1;
        TimeUnit timeUnit = TimeUnit.MINUTES;
        ArrayBlockingQueue<Runnable> queue = new ArrayBlockingQueue<>(10);
        LogRejectedExecutionHandler rejectedHandler = new LogRejectedExecutionHandler();

        ThreadPoolExecutor executor = new ThreadPoolExecutor(minThread, maxThread, alive, timeUnit, queue, rejectedHandler);

        for (int i = 0; i < 1000; i++) {
            final int task = i;
            Runnable runnable = () -> {
                try {
                    Thread.sleep(1000);
                    System.out.println("Task" + task + " from thread: " + Thread.currentThread().getName());
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            };
            executor.execute(runnable);
        }

//        executor.shutdown();
//        executor.shutdownNow();
        executor.awaitTermination(1, TimeUnit.DAYS);
    }

    public static class LogRejectedExecutionHandler implements RejectedExecutionHandler {

        @Override
        public void rejectedExecution(Runnable r, ThreadPoolExecutor executor) {
            System.out.println("Task: " + r + " is rejected");
        }
    }
}

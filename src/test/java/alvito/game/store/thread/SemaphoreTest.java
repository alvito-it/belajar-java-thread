package alvito.game.store.thread;

import org.junit.jupiter.api.Test;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

public class SemaphoreTest {
    @Test
    void create() throws InterruptedException {
        final Semaphore semaphore = new Semaphore(10);
        final ExecutorService executorService = Executors.newFixedThreadPool(100);

        // 100 task dikerjakan dalam 1 detik
//        for (int i = 0; i < 1000; i++) {
//            executorService.execute(() -> {
//                try {
//                    Thread.sleep(1000);
//                    System.out.println("Finish");
//                } catch (InterruptedException e) {
//                    e.printStackTrace();
//                }
//            });
//        }

        // 10 task dikerjakan dalam 1 detik
        for (int i = 0; i < 1000; i++) {
            executorService.execute(() -> {
                try {
                    semaphore.acquire();
                    Thread.sleep(1000);
                    System.out.println("Finish");
                } catch (InterruptedException e) {
                    e.printStackTrace();
                } finally {
                    semaphore.release();
                }
            });
        }

        executorService.shutdown();
        executorService.awaitTermination(1, TimeUnit.DAYS);
    }
}

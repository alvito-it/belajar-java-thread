package alvito.game.store.thread;

import org.junit.jupiter.api.Test;

import java.util.concurrent.*;

public class CyclicBarrierTest {
    @Test
    void create() throws InterruptedException {
        final CyclicBarrier cyclicBarrier = new CyclicBarrier(5);

        // Runnable pada parameter kedua akan dijalankan oleh thread yang terakhir memasuki barrier
        final CyclicBarrier cyclicBarrierAction = new CyclicBarrier(5, () -> {
            System.out.println(Thread.currentThread().getName() + " start working");
        });

        final ExecutorService executorService = Executors.newFixedThreadPool(10);

        for (int i = 0; i < 5; i++) {
            executorService.execute(() -> {
                try {
                    System.out.println(Thread.currentThread().getName() + " is waiting until the slot that was determine is filled");
                    cyclicBarrier.await();
                    System.out.println(Thread.currentThread().getName() + " start working");
                } catch (InterruptedException | BrokenBarrierException e) {
                    e.printStackTrace();
                }
            });
        }

        executorService.shutdown();
        executorService.awaitTermination(1, TimeUnit.DAYS);
    }
}

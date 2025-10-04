package alvito.game.store.thread;

import org.junit.jupiter.api.Test;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Phaser;
import java.util.concurrent.TimeUnit;

public class PhaserTest {
    @Test
    void countDownLatch() throws InterruptedException {
        Phaser phaser = new Phaser();
        ExecutorService executorService = Executors.newFixedThreadPool(10);

        phaser.bulkRegister(5);
        for (int i = 0; i < 5; i++) {
            executorService.execute(() -> {
                try {
                    // phaser.register();  // Single register
                    System.out.println("Start task");
                    Thread.sleep(2_000);
                    System.out.println("End task");
                } catch (InterruptedException e) {
                    e.printStackTrace();
                } finally {
                    phaser.arrive();
                }
            });
        }

        executorService.execute(() -> {
            phaser.awaitAdvance(0);
            System.out.println("All tasks finished");
        });

        executorService.shutdown();
        executorService.awaitTermination(1, TimeUnit.DAYS);
    }

    @Test
    void cyclicBarrier() throws InterruptedException {
        Phaser phaser = new Phaser();
        ExecutorService executorService = Executors.newFixedThreadPool(10);

        phaser.bulkRegister(5);

        for (int i = 0; i < 5; i++) {
            executorService.execute(() -> {
                phaser.arriveAndAwaitAdvance();
                System.out.println("Done waiting");
            });
        }

        executorService.shutdown();
        executorService.awaitTermination(1, TimeUnit.DAYS);
    }
}

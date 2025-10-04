package alvito.game.store.thread;

import org.junit.jupiter.api.Test;

import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ThreadLocalTest {
    @Test
    void create() throws InterruptedException {
        Random random = new Random();
        UserService userService = new UserService();
        ExecutorService executorService = Executors.newFixedThreadPool(50);

        for (int i = 1; i <= 50; i++) {
            final int index = i;
            executorService.execute(() -> {
                try {
                    userService.setUser("User-" + index);
                    Thread.sleep(1000 + random.nextInt(3000));
                    userService.doAction();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            });
        }

        executorService.shutdown();
        executorService.awaitTermination(1, TimeUnit.DAYS);
    }
}

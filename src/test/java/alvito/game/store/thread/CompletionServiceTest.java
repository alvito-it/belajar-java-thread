package alvito.game.store.thread;

import org.junit.jupiter.api.Test;

import java.util.Random;
import java.util.concurrent.*;

public class CompletionServiceTest {
    private Random random = new Random();

    @Test
    void create() throws InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(10);
        CompletionService<String> completionService = new ExecutorCompletionService<>(executorService);

        // Submit task
        Executors.newSingleThreadExecutor().execute(() -> {
            for (int i = 0; i < 100; i++) {
                final var task = i;
                completionService.submit(() -> {
                   Thread.sleep(random.nextInt(2000));
                   return "Task-" + task;
                });
            }
        });

        // Poll task
        Executors.newSingleThreadExecutor().execute(() -> {
            while (true) {
                try {
                    Future<String> future = completionService.poll(5, TimeUnit.SECONDS);
                    if(future == null) {
                        break;
                    } else {
                        System.out.println(future.get());
                    }
                } catch (InterruptedException | ExecutionException e) {
                    break;
                }
            }
        });

        // executorService.shutdown();
        executorService.awaitTermination(1, TimeUnit.DAYS);
        executorService.shutdown();
    }
}

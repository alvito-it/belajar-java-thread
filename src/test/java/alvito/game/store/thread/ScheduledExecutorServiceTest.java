package alvito.game.store.thread;

import org.junit.jupiter.api.Test;

import java.util.concurrent.*;

public class ScheduledExecutorServiceTest {
    @Test
    void delayedJob() throws InterruptedException, ExecutionException {
        ScheduledExecutorService executorService = Executors.newScheduledThreadPool(10);

        Callable<String> callable = () -> "Hello Alvito";

        ScheduledFuture<String> future = executorService.schedule(callable, 5, TimeUnit.SECONDS);

        System.out.println(future.getDelay(TimeUnit.MILLISECONDS));

        System.out.println(future.get());

        executorService.shutdown();
        executorService.awaitTermination(1, TimeUnit.DAYS);
    }

    @Test
    void periodicJob() throws InterruptedException {
        ScheduledExecutorService executorService = Executors.newScheduledThreadPool(10);

        Runnable runnable = () -> System.out.println("Hello Alvito");

        ScheduledFuture<?> future = executorService.scheduleAtFixedRate(runnable, 2, 2, TimeUnit.SECONDS);

        System.out.println(future.getDelay(TimeUnit.MILLISECONDS));

        executorService.awaitTermination(1, TimeUnit.DAYS);
    }
}

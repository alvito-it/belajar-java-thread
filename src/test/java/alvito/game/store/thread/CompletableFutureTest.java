package alvito.game.store.thread;

import org.junit.jupiter.api.Test;

import java.util.Random;
import java.util.concurrent.*;
import java.util.function.Function;

public class CompletableFutureTest {
    private ExecutorService executorService = Executors.newFixedThreadPool(10);

    private Random random = new Random();

    public Future<String> getValue() {
        CompletableFuture<String> future = new CompletableFuture<>();

        executorService.execute(() -> {
            try {
                Thread.sleep(2_000);
                future.complete("Success");
            } catch (InterruptedException e) {
                future.completeExceptionally(e);
            }
        });

        return future;
    }

    @Test
    void create() throws ExecutionException, InterruptedException {
        Future<String> future = getValue();
        System.out.println(future.get());
    }

    private void execute(CompletableFuture<String> future, String value) {
        executorService.execute(() -> {
            try {
                Thread.sleep(1000 + random.nextInt(5000));
                future.complete(value);
            } catch (InterruptedException e) {
                future.completeExceptionally(e);
            }
        });
    }

    public Future<String> getFastest() {
        CompletableFuture<String> future = new CompletableFuture<>();

        execute(future, "Thread 1");
        execute(future, "Thread 2");
        execute(future, "Thread 3");

        return future;
    }

    @Test
    void createFastest() throws ExecutionException, InterruptedException {
        Future<String> future = getFastest();

        System.out.println(future.get());
    }

    public CompletableFuture<String> getValueForCompletionStage() {
        CompletableFuture<String> future = new CompletableFuture<>();

        executorService.execute(() -> {
            try {
                Thread.sleep(2_000);
                future.complete("Muhammad Alvito Madisyahputra");
            } catch (InterruptedException e) {
                future.completeExceptionally(e);
            }
        });

        return future;
    }

    @Test
    void createCompletionStage() throws ExecutionException, InterruptedException {
        CompletableFuture<String> future = getValueForCompletionStage();

        CompletableFuture<String[]> future2 = future
                .thenApply(value -> value.toUpperCase())
                .thenApply(value -> value.split(" "));

        String[] values = future2.get();

        for (String value : values) {
            System.out.println(value);
        }
    }
}

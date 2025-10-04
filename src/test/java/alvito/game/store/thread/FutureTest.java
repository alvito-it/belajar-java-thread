package alvito.game.store.thread;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.concurrent.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class FutureTest {
    @Test
    void create() throws ExecutionException, InterruptedException {
        ExecutorService executorService = Executors.newSingleThreadExecutor();

        Callable<String> callable = new Callable<String>() {
            @Override
            public String call() throws Exception {
                Thread.sleep(5_000);
                return "Hi";
            }
        };

        Future<String> future = executorService.submit(callable);

//        int dotCount = 0;

        while (!future.isDone()) {
//            dotCount = (dotCount % 3) + 1; // nilai 1, 2, 3 berulang
//            String dots = ".".repeat(dotCount);
//
//            System.out.print("\rWaiting Result" + dots + "   "); // \r untuk meng-overwrite baris

//            Thread.sleep(500);

            System.out.println("Waiting Result");
            Thread.sleep(1000);
        }

        System.out.println(future.get());

        System.out.println("Selesai Future");
    }

    @Test
    void cancel() throws ExecutionException, InterruptedException {
        ExecutorService executorService = Executors.newSingleThreadExecutor();

        Callable<String> callable = new Callable<String>() {
            @Override
            public String call() throws Exception {
                Thread.sleep(5_000);
                return "Hi";
            }
        };

        Future<String> future = executorService.submit(callable);

        Thread.sleep(2_000);
        future.cancel(true);

        System.out.println(future.isCancelled());

        System.out.println(future.get());

        System.out.println("Selesai Future");
    }

    @Test
    void invokeAll() throws ExecutionException, InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(10);

        List<Callable<String>> callables = IntStream.range(1, 11).mapToObj(value -> (Callable<String>) () -> {
            Thread.sleep(value * 500L);
            return String.valueOf(value);
        }).collect(Collectors.toList());

//        One by one (1 * 500ms + 2 * 500ms + 3 * 500ms + ... + 10 * 500 ms = 27.500ms)
//        for (Callable<String> stringCallable : callables) {
//            Future<String> future = executorService.submit(stringCallable);
//            System.out.println(future.get());
//        }

        // Parallel (10 * 500ms = 5.000ms)
        List<Future<String>> futures = executorService.invokeAll(callables);

        for (Future<String> future : futures) {
            System.out.println(future.get());
        }
    }

    @Test
    void invokeAny() throws ExecutionException, InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(10);

        List<Callable<String>> callables = IntStream.range(1, 11).mapToObj(value -> (Callable<String>) () -> {
            Thread.sleep(value * 500L);
            return String.valueOf(value);
        }).collect(Collectors.toList());

        String value = executorService.invokeAny(callables);

        System.out.println(value);
    }
}

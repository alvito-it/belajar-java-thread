package alvito.game.store.thread;

import org.junit.jupiter.api.Test;

import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveAction;
import java.util.concurrent.TimeUnit;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class ParallelStreamTest {
    @Test
    void create() {
        Stream<Integer> stream = IntStream.range(0, 1000).boxed();
        stream.parallel().forEach(value -> {
            System.out.println(Thread.currentThread().getName() + ": " + value);
        });
    }

    @Test
    void customPool() throws InterruptedException {
        ForkJoinPool pool = new ForkJoinPool(4);

        pool.execute(() -> {
            Stream<Integer> stream = IntStream.range(0, 1000).boxed();
            stream.parallel().forEach(value -> {
                System.out.println(Thread.currentThread().getName() + ": " + value);
            });
        });

        pool.shutdown();
        pool.awaitTermination(1, TimeUnit.DAYS);
    }
}

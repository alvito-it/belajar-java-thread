package alvito.game.store.thread;

import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.*;

public class ConcurrentMapTest {
    @Test
    void create() throws InterruptedException {
        CountDownLatch countDownLatch = new CountDownLatch(100);
        ConcurrentMap<Integer, String> map = new ConcurrentHashMap<>();
        ExecutorService executorService = Executors.newFixedThreadPool(100);

        for (int i = 0; i < 100; i++) {
            final int index = i;
            executorService.execute(() -> {
                try {
                    Thread.sleep(1000);
                    map.putIfAbsent(index, "Data-" + index);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                } finally {
                    countDownLatch.countDown();
                }
            });
        }

        executorService.execute(() -> {
            try {
                countDownLatch.await();
                map.forEach((integer, s) -> {
                    System.out.println(integer + ". " + s);
                });
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        executorService.shutdown();
        executorService.awaitTermination(1, TimeUnit.DAYS);
    }

    @Test
    void conversionFromRegularCollection() {
        List<String> list = List.of("Alvito", "Budi", "Joko");

        List<String> synchronizedList = Collections.synchronizedList(list);
    }
}

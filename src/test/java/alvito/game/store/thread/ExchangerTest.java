package alvito.game.store.thread;

import org.junit.jupiter.api.Test;

import java.util.concurrent.Exchanger;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ExchangerTest {
    @Test
    void create() throws InterruptedException {
        Exchanger<String> exchanger = new Exchanger<>();
        ExecutorService executorService = Executors.newFixedThreadPool(10);

        executorService.execute(() -> {
            try {
                Thread.sleep(1000);
                System.out.println("Thread 1 send \"money\"");
                String result = exchanger.exchange("Money");
                System.out.println("Thread 1 receive " + result);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        executorService.execute(() -> {
            try {
                Thread.sleep(4000);
                System.out.println("Thread 2 send \"gold\"");
                String result = exchanger.exchange("Gold");
                System.out.println("Thread 2 receive " + result);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        executorService.shutdown();
        executorService.awaitTermination(1, TimeUnit.DAYS);
    }
}

package alvito.game.store.thread;

import org.junit.jupiter.api.Test;

public class ThreadTest {
    @Test
    void mainThread() {
        String threadName = Thread.currentThread().getName();
        System.out.println(threadName);
    }

    @Test
    void createThread() {
        Runnable runnable = () -> {
            System.out.println("Hello from thread: " + Thread.currentThread().getName());
        };

        Thread thread = new Thread(runnable);
        thread.start();

        System.out.println("Program Selesai");
    }

    @Test
    void threadSleep() throws InterruptedException {
        Runnable runnable = () -> {
            try {
                Thread.sleep(2_000);
                System.out.println("Hello from thread: " + Thread.currentThread().getName());
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        };

        Thread thread = new Thread(runnable);
        thread.start();

        System.out.println("Program Selesai");

        Thread.sleep(3_000);
    }

    @Test
    void threadJoin() throws InterruptedException {
        Runnable runnable = () -> {
            try {
                Thread.sleep(2_000);
                System.out.println("Hello from thread: " + Thread.currentThread().getName());
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        };

        Thread thread = new Thread(runnable);
        thread.start();
        System.out.println("Memuat...");
        thread.join();
        System.out.println("Program Selesai");
    }

    @Test
    void threadInterruptIncorrect() throws InterruptedException {
        Runnable runnable = () -> {
            for (int i = 0; i < 10; i++) {
                System.out.println("Runnable: " + i);
                try {
                    Thread.sleep(1_000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        };

        Thread thread = new Thread(runnable);
        thread.start();
        System.out.println("Memuat...");
        Thread.sleep(5_000);
        thread.interrupt();
        thread.join();
        System.out.println("Program Selesai");
    }

    @Test
    void threadInterruptCorrect() throws InterruptedException {
        Runnable runnable = () -> {
            for (int i = 0; i < 10; i++) {
                System.out.println("Runnable: " + i);
                try {
                    Thread.sleep(1_000);
                } catch (InterruptedException e) {
                    return;
                }
            }
        };

        Thread thread = new Thread(runnable);
        thread.start();
        System.out.println("Memuat...");
        Thread.sleep(5_000);
        thread.interrupt();
        thread.join();
        System.out.println("Program Selesai");
    }

    @Test
    void threadInterruptManual() throws InterruptedException {
        Runnable runnable = () -> {
            for (int i = 0; i < 10; i++) {
                if(Thread.interrupted()) {
                    return;
                }
                System.out.println("Runnable: " + i);
            }
        };

        Thread thread = new Thread(runnable);
        thread.start();
        System.out.println("Memuat...");
        Thread.sleep(5_000);
        thread.interrupt();
        thread.join();
        System.out.println("Program Selesai");
    }

    @Test
    void threadName() {
        Thread thread = new Thread(() -> {
            System.out.println("Run in thread: " + Thread.currentThread().getName());
        });

        thread.setName("Alvito");
        thread.start();
    }

    @Test
    void threadState() throws InterruptedException {
        Thread thread = new Thread(() -> {
            System.out.println(Thread.currentThread().getState());
            System.out.println("Run in thread: " + Thread.currentThread().getName());
        });

        thread.setName("Alvito");
        System.out.println(thread.getState());

        thread.start();
        thread.join();
        System.out.println(thread.getState());
    }
}

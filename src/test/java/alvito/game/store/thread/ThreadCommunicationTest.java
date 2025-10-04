package alvito.game.store.thread;

import org.junit.jupiter.api.Test;

public class ThreadCommunicationTest {
    private String message = null;

    @Test
    void manual() throws InterruptedException {
        Thread thread1 = new Thread(() -> {
            while (message == null) {
                // wait
            }
            System.out.println(message);
        });

        Thread thread2 = new Thread(() -> {
           this.message = "Hello Alvito";
        });

        thread2.start();
        thread1.start();

        thread2.join();
        thread1.join();
    }

    @Test
    void waitAndNotify() throws InterruptedException {
        final Object lock = new Object();

        Thread thread1 = new Thread(() -> {
           synchronized (lock) {
               try {
                   lock.wait();
                   System.out.println(this.message);
               } catch (InterruptedException e) {
                   e.printStackTrace();
               }

           }
        });

        Thread thread2 = new Thread(() -> {
            synchronized (lock) {
                this.message = "Hello Alvito";
                lock.notify();
            }
        });

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();
    }

    @Test
    void waitAndNotifyAll() throws InterruptedException {
        final Object lock = new Object();

        Thread thread1 = new Thread(() -> {
            synchronized (lock) {
                try {
                    lock.wait();
                    System.out.println(this.message);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

            }
        });

        Thread thread3 = new Thread(() -> {
            synchronized (lock) {
                try {
                    lock.wait();
                    System.out.println(this.message);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

            }
        });

        Thread thread2 = new Thread(() -> {
            synchronized (lock) {
                this.message = "Hello Alvito";
                lock.notifyAll();
            }
        });

        thread1.start();
        thread3.start();

        thread2.start();

        thread1.join();
        thread3.join();

        thread2.join();
    }
}

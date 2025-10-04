package alvito.game.store.thread;

import org.junit.jupiter.api.Test;

import java.util.Comparator;
import java.util.concurrent.*;

public class BlockingQueueTest {
    @Test
    void arrayBlockingQueue() throws InterruptedException {
        BlockingQueue<String> queue = new ArrayBlockingQueue<>(5);
        ExecutorService executorService = Executors.newFixedThreadPool(15);

        for (int i = 0; i < 10; i++) {
            final int index = i;
            executorService.execute(() -> {
                try {
                    queue.put("Data " + index);
                    System.out.println("Sukses menambahkan data");
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            });
        }

        executorService.execute(() -> {
            while (true) {
                try {
                    Thread.sleep(2000);
                    String value = queue.take();
                    System.out.println("Receive " + value);
                    if (queue.isEmpty()) {
                        break;
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        executorService.shutdown();
        executorService.awaitTermination(1, TimeUnit.DAYS);
    }

    @Test
    void linkedBlockingQueue() throws InterruptedException {
        // Specified capacity is optional for LinkedBlockingQueue
        BlockingQueue<String> queue = new LinkedBlockingQueue<>();
        ExecutorService executorService = Executors.newFixedThreadPool(15);

        for (int i = 0; i < 10; i++) {
            final int index = i;
            executorService.execute(() -> {
                try {
                    queue.put("Data " + index);
                    System.out.println("Sukses menambahkan data");
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            });
        }

        executorService.execute(() -> {
            while (true) {
                try {
                    Thread.sleep(2000);
                    String value = queue.take();
                    System.out.println("Receive " + value);
                    if (queue.isEmpty()) {
                        break;
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        executorService.shutdown();
        executorService.awaitTermination(1, TimeUnit.DAYS);
    }

    @Test
    void priorityBlockingQueue() throws InterruptedException {
        BlockingQueue<Integer> queue = new PriorityBlockingQueue<>(10, Comparator.reverseOrder());
        ExecutorService executorService = Executors.newFixedThreadPool(15);

        for (int i = 0; i < 10; i++) {
            final int index = i;
            executorService.execute(() -> {
                try {
                    queue.put(index);
                    System.out.println("Sukses menambahkan data");
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            });
        }

        executorService.execute(() -> {
            while (true) {
                try {
                    Thread.sleep(2000);
                    Integer value = queue.take();
                    System.out.println("Receive data " + value);
                    if (queue.isEmpty()) {
                        break;
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        executorService.shutdown();
        executorService.awaitTermination(1, TimeUnit.DAYS);
    }

    @Test
    void delayQueue() throws InterruptedException {
        BlockingQueue<ScheduledFuture<String>> queue = new DelayQueue<>();
        ScheduledExecutorService executorService = Executors.newScheduledThreadPool(10);

        for (int i = 1; i <= 10; i++) {
            final int index = i;
            ScheduledFuture<String> scheduleFuture = executorService.schedule(() -> "Data " + index, index, TimeUnit.SECONDS);
            queue.put(scheduleFuture);
        }

        executorService.execute(() -> {
            while (true) {
                try {
                    ScheduledFuture<String> result = queue.take();
                    System.out.println("Receive " + result.get());
                    if (queue.isEmpty()) {
                        break;
                    }
                } catch (InterruptedException | ExecutionException e) {
                    e.printStackTrace();
                }
            }
        });

        executorService.shutdown();
        executorService.awaitTermination(1, TimeUnit.DAYS);
    }

    @Test
    void synchronousQueue() throws InterruptedException {
        BlockingQueue<String> queue = new SynchronousQueue<>();
        ExecutorService executorService = Executors.newFixedThreadPool(15);

        for (int i = 0; i < 10; i++) {
            final int index = i;
            executorService.execute(() -> {
                try {
                    queue.put("Data-" + index);
                    System.out.println("Sukses menambahkan data: data-" + index);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            });
        }

        executorService.execute(() -> {
            while (true) {
                try {
                    Thread.sleep(2000);
                    String value = queue.take();
                    System.out.println("Receive data " + value);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        executorService.shutdown();
        executorService.awaitTermination(1, TimeUnit.DAYS);
    }

    @Test
    void linkedBlockingDeque() throws InterruptedException {
        BlockingDeque<String> queue = new LinkedBlockingDeque<>();
        ExecutorService executorService = Executors.newSingleThreadExecutor();

        for (int i = 0; i < 10; i++) {
            final int index = i;
            executorService.execute(() -> {
                try {
                    queue.putLast("Data-" + index);
                    System.out.println("Sukses menambahkan data: data-" + index);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            });
        }

        executorService.execute(() -> {
            while (true) {
                try {
                    Thread.sleep(2000);
                    String value = queue.takeLast();
                    System.out.println("Receive data " + value);
                    if(queue.isEmpty()) {
                        break;
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        executorService.shutdown();
        executorService.awaitTermination(1, TimeUnit.DAYS);
    }

    @Test
    void linkedTransferQueue() throws InterruptedException {
        TransferQueue<String> queue = new LinkedTransferQueue<>();
        ExecutorService executorService = Executors.newFixedThreadPool(15);

        for (int i = 0; i < 10; i++) {
            final int index = i;
            executorService.execute(() -> {
                try {
                    queue.transfer("Data-" + index);
                    // queue.tryTransfer("Data-" + index, 5, TimeUnit.SECONDS);
                    System.out.println("Sukses menambahkan data: data-" + index);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            });
        }

        executorService.execute(() -> {
            while (true) {
                try {
                    Thread.sleep(2000);
                    String value = queue.take();
                    System.out.println("Receive data " + value);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        executorService.shutdown();
        executorService.awaitTermination(1, TimeUnit.DAYS);
    }
}

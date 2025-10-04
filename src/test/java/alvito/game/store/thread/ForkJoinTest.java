package alvito.game.store.thread;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.concurrent.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ForkJoinTest {
    @Test
    void create() {
        // System.out.println(Runtime.getRuntime().availableProcessors());
        ForkJoinPool forkJoinPool1 = ForkJoinPool.commonPool(); // total available processors
        ForkJoinPool forkJoinPool2 = new ForkJoinPool(4);

        ExecutorService forkJoinPool3 = Executors.newWorkStealingPool(); // total available processors
        ExecutorService forkJoinPool4 = Executors.newWorkStealingPool(4);
    }

    public static class SimpleForkJoinTask extends RecursiveAction {
        private List<Integer> list;

        public SimpleForkJoinTask(List<Integer> list) {
            this.list = list;
        }

        @Override
        protected void compute() {
            if(list.size() <= 10) {
                // eksekusi
                doCompute();
            } else {
                // fork
                forkCompute();
            }
        }

        private void doCompute() {
            this.list.forEach(integer -> System.out.println(Thread.currentThread().getName() + ": " + integer));
        }

        private void forkCompute() {
            List<Integer> list1 = this.list.subList(0, this.list.size() / 2);
            SimpleForkJoinTask task1 = new SimpleForkJoinTask(list1);

            List<Integer> list2 = this.list.subList(this.list.size() / 2, this.list.size());
            SimpleForkJoinTask task2 = new SimpleForkJoinTask(list2);

            ForkJoinTask.invokeAll(task1, task2);
        }
    }

    @Test
    void recursiveAction() throws InterruptedException {
        ForkJoinPool forkJoinPool = new ForkJoinPool(4);
        List<Integer> numbers = IntStream.range(0, 1000).boxed().collect(Collectors.toList());

        SimpleForkJoinTask task = new SimpleForkJoinTask(numbers);
        forkJoinPool.execute(task);

        forkJoinPool.shutdown();
        forkJoinPool.awaitTermination(1, TimeUnit.DAYS);
    }

    public static class TotalForkJoinTask extends RecursiveTask<Long> {
        private List<Integer> list;

        public TotalForkJoinTask(List<Integer> list) {
            this.list = list;
        }

        @Override
        protected Long compute() {
            if(list.size() <= 10) {
                return doCompute();
            } else {
                return forkCompute();
            }
        }

        private Long doCompute() {
            return this.list.stream()
                    .mapToLong(value -> value)
                    .peek(value -> System.out.println(Thread.currentThread().getName() + ": " + value))
                    .sum();
        }

        private Long forkCompute() {
            List<Integer> list1 = this.list.subList(0, this.list.size() / 2);
            TotalForkJoinTask task1 = new TotalForkJoinTask(list1);

            List<Integer> list2 = this.list.subList(this.list.size() / 2, this.list.size());
            TotalForkJoinTask task2 = new TotalForkJoinTask(list2);

            ForkJoinTask.invokeAll(task1, task2);

            return task1.join() + task2.join();
        }
    }

    @Test
    void recursiveTask() throws InterruptedException, ExecutionException {
        ForkJoinPool forkJoinPool = ForkJoinPool.commonPool();
        List<Integer> numbers = IntStream.range(0, 1000).boxed().collect(Collectors.toList());

        TotalForkJoinTask task = new TotalForkJoinTask(numbers);
        ForkJoinTask<Long> submit = forkJoinPool.submit(task);

        Long result = submit.get();
        System.out.println(result);

        long sum = numbers.stream().mapToLong(value -> value).sum();
        System.out.println(sum);

        forkJoinPool.shutdown();
        forkJoinPool.awaitTermination(1, TimeUnit.DAYS);
    }
}

package alvito.game.store.thread;

public class SynchronizedCounter {
    private Long value = 0L;

    // Synchronized Method
//    public synchronized void increment() {
//        value++;
//    }

    public void increment() {
        // Synchronized Statement
        synchronized (this) {
            value++;
        }
    }

    public Long getValue() {
        return value;
    }
}

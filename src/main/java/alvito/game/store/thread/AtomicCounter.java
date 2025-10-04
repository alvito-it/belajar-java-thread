package alvito.game.store.thread;

import java.util.concurrent.atomic.AtomicLong;

public class AtomicCounter {
    private AtomicLong value = new AtomicLong(0);

    public void increment() {
        value.incrementAndGet();
    }

    public long getValue() {
        return value.get();
    }
}

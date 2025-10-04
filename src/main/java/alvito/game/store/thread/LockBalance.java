package alvito.game.store.thread;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class LockBalance {
    private Long value;

    final private Lock lock = new ReentrantLock();

    public LockBalance(Long value) {
        this.value = value;
    }

    public Long getValue() {
        return value;
    }

    public void setValue(Long value) {
        this.value = value;
    }

    public static void transfer(LockBalance from, LockBalance to, Long value) throws InterruptedException {
        if(from.lock.tryLock(5, TimeUnit.SECONDS)) {
            try {
                if(to.lock.tryLock(5, TimeUnit.SECONDS)) {
                    try {
                        Thread.sleep(1000);
                        from.setValue(from.getValue() - value);
                        to.setValue(to.getValue() + value);
                    } finally {
                        to.lock.unlock();
                    }
                } else {
                    System.out.println("Gagal lock to, abort.");
                }
            } finally {
                from.lock.unlock();
            }
        }
    }
}

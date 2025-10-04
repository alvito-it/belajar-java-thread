package alvito.game.store.thread;

import java.util.concurrent.atomic.AtomicBoolean;

public class AtomicBook {
    private final AtomicBoolean isBorrowed = new AtomicBoolean(false);

    public void borrow(String user) {
        if(isBorrowed.compareAndSet(false, true)) {
            System.out.println(user + " telah berhasil meminjam buku.");
        } else {
            System.out.println(user + " gagal meminjam buku, sudah dipinjam.");
        }
    }

    public Boolean getBorrowed() {
        return isBorrowed.get();
    }
}

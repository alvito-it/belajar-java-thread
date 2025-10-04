package alvito.game.store.thread;

public class Book {
    private Boolean isBorrowed = false;

    public void borrow(String user) {
        if(!isBorrowed) {
            System.out.println(user + " telah berhasil meminjam buku.");
            this.isBorrowed = true;
        } else {
            System.out.println(user + " gagal meminjam buku, sudah dipinjam.");
        }
    }

    public Boolean getBorrowed() {
        return isBorrowed;
    }
}

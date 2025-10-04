package alvito.game.store.thread;

public class MainApp {
    public static void main(String[] args) {
        String threadName = Thread.currentThread().getName();
        System.out.println(threadName);
    }
}

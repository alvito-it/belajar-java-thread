package alvito.game.store.thread;

public class UserService {
    private final ThreadLocal<String> threadLocal = new ThreadLocal<>();
    // private String user;
    public void setUser(String user) {
        threadLocal.set(user);
        // this.user = user;
    }
    public void doAction() {
        String user = threadLocal.get();
        System.out.println(user + " do action in thread-" + Thread.currentThread().getName());
        // System.out.println(this.user + " do action in thread-" + Thread.currentThread().getName());
    }
}

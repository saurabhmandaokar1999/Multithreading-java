package ThreadManagement;

public class CurrentThreadJoin {
    public static void main(String[] args) throws InterruptedException {
        Thread current = Thread.currentThread(); // main thread
        System.out.println("Before join");
        current.join(); // main waits for itself
        System.out.println("This line never executes");
    }
}

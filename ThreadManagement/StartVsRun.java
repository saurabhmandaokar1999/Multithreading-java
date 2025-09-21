package ThreadManagement;
class MyThread extends Thread {
    @Override
    public void run() {
        System.out.println("Thread is running: " + Thread.currentThread().getName());
    }
}
public class StartVsRun {
     public static void main(String[] args) {
        MyThread t = new MyThread();
        t.start(); // new thread created
        t.run();   // executes on main thread
    }
}

package ThreadManagement;

class PriorityDemo extends Thread {
    public void run() {
        System.out.println(getName() + " priority " + getPriority());
    }
}
public class ThreadPriorityTest {
    public static void main(String[] args) {
        Thread t1 = new PriorityDemo(); t1.setPriority(Thread.MIN_PRIORITY);//min=1
        Thread t2 = new PriorityDemo(); t2.setPriority(Thread.MAX_PRIORITY);//max=10
        t1.start(); t2.start();
    }
}
//Q: Will a MAX_PRIORITY thread always run first?
//A: No. Depends on OS scheduler.

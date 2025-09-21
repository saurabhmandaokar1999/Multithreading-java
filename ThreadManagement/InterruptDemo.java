package ThreadManagement;

public class InterruptDemo {
     public static void main(String[] args) throws InterruptedException {
        Thread t = new Thread(() -> {
            try {
                while(true) {
                    System.out.println("Working...");
                    Thread.sleep(1000);
                }
            } catch (InterruptedException e) {
                System.out.println("Interrupted while sleeping");
            }
        });
        t.start();
        Thread.sleep(2000);
        t.interrupt(); // request interruption
    }
}
//Q: What is difference between isInterrupted() and interrupted()?
//A: isInterrupted() checks without clearing. interrupted() checks and clears the flag.
package ThreadManagement;

public class SleepJoin {
      public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(() -> {
            for(int i=1; i<=3; i++){
                System.out.println("Worker step " + i);
                try { Thread.sleep(500); } catch(Exception e){}
            }
        });
        worker.start();
        worker.join(); // main waits for worker
        System.out.println("Main resumes after join");
    }
}

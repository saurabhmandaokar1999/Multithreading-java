package ThreadManagement;

public class Deadlock {
    public static void main(String[] args) {

    String lock1 = "Java";
    String lock2 = "Java2";

    Thread t1 = new Thread(()->{
        synchronized(lock1){
            try{
                Thread.sleep(100);
                System.out.println("Thread 1 locked lock1");
            }catch(Exception e){
                System.out.println(e);
            }
            //To furthre execute this thread needs lock2 which is locked by t2
            synchronized(lock2){
                System.out.println("Thread 1 locked lock2");
            }
        }
    });
    Thread t2 = new Thread(()->{
        synchronized(lock2){
            try{
                Thread.sleep(100);
            }catch(Exception e){
                System.out.println(e);
            }
            //To furthre execute this thread needs lock1 which is locked by t1
            synchronized(lock1){
                System.out.println("Thread 2 locked lock1");
            }
        }
    });
    t1.start();
    t2.start();
    }
}

package ThreadCreation;

public class ThreadCreation {
        public static void main(String[] args) {
        //Makeing Thread1 class for normal approach
        /*Thread1 t1 = new Thread1();
        t1.start();*/
        
        //Traditional approach to create a thread
        //this is anonymous class approach
        /*Thread t = new Thread(new Runnable() {
            @Override
            public void run() {
                System.out.println("Hello from a thread!");
                System.out.println(Thread.currentThread().getName());
            }
        },"this is a message");*/

        //This is lambda function approach to create a thread
        //Runnable is a functional interface so can be implemented using lambda function
        Thread t = new Thread(()->{
            System.out.println("Hello from a thread!");
            System.out.println(Thread.currentThread().getName());
        },"this is a message");
        t.start();
    }
}

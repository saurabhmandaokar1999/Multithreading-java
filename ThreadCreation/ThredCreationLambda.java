package ThreadCreation;

public class ThredCreationLambda {
    public static void main(String[] args) {
        Thread t1 = new Thread(()->{
                System.out.println("Thread started");
        });
        t1.start();
    }
}

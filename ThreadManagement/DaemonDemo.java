package ThreadManagement;

public class DaemonDemo {
    public static void main(String[] args) {
        Thread daemon = new Thread(() -> {
            while(true) System.out.println("Daemon running");
        });
        daemon.setDaemon(true);//if set false then it will run infinitely
        daemon.start();
        System.out.println("Main ends");
    }
}

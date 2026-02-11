
import java.util.concurrent.*;

public class CallableExample {
    public static void main(String[] args) throws InterruptedException,ExecutionException,CancellationException {
        Callable c = ()->{
            return 10;
        };
        ExecutorService e = Executors.newFixedThreadPool(3);
       Future<Integer> ans = e.submit(c);
       System.out.println(ans.get());
    }
}

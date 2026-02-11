import java.util.*;
import java.util.concurrent.*;

public class ExecutorServiceExample {
    public static void main(String[] args)
            throws Exception {

        ExecutorService exc =
                Executors.newFixedThreadPool(3);

        List<Future<Integer>> list = new ArrayList<>();

        for (int i = 0; i < 10; i++) {
            int temp = i;

            list.add(exc.submit(() -> {
                System.out.println(temp);
                return temp * 10;
            }));
        }

        for (Future<Integer> f : list) {
            System.out.println("Output " + f.get());
        }

        exc.shutdown();
    }
}

import java.util.LinkedList;
import java.util.Queue;

class CustomBuffer{
    private final Queue<Integer> q = new LinkedList<>();
    private int size ;
    public CustomBuffer(int size){
        this.size = size;
    }

    public synchronized void produce(int i){
        if(q.size()>this.size){
            try{wait();}catch(InterruptedException e){}
        }
        q.offer(i);
        System.out.println(i+" Produced");
        notifyAll();
    }
    public synchronized void consume(){
        if(q.isEmpty()){
             try{wait();}catch(InterruptedException e){}
        }
        int p = q.poll();
        System.out.println(p+" Consumed");
        notifyAll();
    }
}
public class PoducerConsumer{
    public static void main(String[] args) {
        CustomBuffer b = new CustomBuffer(5);
        Thread producer =new Thread(()->{
            for(int i = 0; i< 100; i++){
                try {
                    b.produce(i);
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                }
            }
        });
        Thread consumer =new Thread(()->{
            for(int i = 0; i< 100; i++){
                try {
                    b.consume();
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                }
            }
        });
        producer.start();
        consumer.start();
    }
}
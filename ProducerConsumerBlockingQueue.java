import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ProducerConsumerBlockingQueue {

    private final BlockingQueue<Integer> bq = new ArrayBlockingQueue<>(5);

    private static final ProducerConsumerBlockingQueue pq = new ProducerConsumerBlockingQueue();

    public static void main(String[] args) {
        Thread p1 = new Thread(pq.new Producer());
        Thread c1 = new Thread(pq.new Consumer());
        ExecutorService service = Executors.newFixedThreadPool(2);
        service.submit(p1);
        service.submit(c1);
    }


    class Producer implements Runnable {

        @Override
        public void run() {
           for(int i=0;i<10;i++){
                try {
                    bq.put(i);
                    System.out.println("Produced item " + i);
                } catch (InterruptedException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
           }
        }
        
    }

    class Consumer implements Runnable{

        @Override
        public void run() {
            for(int i=0;i<10;i++){
                try {
                     int element  = bq.take();
                    System.out.println("Consumed element  " + element);
                } catch (InterruptedException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
            }
        }
        
    }
}

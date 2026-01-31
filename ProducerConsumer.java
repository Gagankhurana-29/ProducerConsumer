import java.util.*;

public class ProducerConsumer {

Queue<Integer> qu = new LinkedList<>();

public static void main(String[] args) {

    ProducerConsumer pc = new ProducerConsumer();

Thread p1 = new Thread(pc.new Producer()); 
Thread c1 = new Thread(pc.new Consumer());

    p1.start();c1.start();

}

public synchronized void consume() throws InterruptedException{
    while (qu.isEmpty()) {
        System.out.println("Consumer waiting");
        wait();
    }
    int data = qu.poll();
    System.out.println("Consumed data "+data);
    notifyAll();
}

public synchronized void produce(int i) throws InterruptedException{
    while (qu.size()==5) {
        System.out.println("Producer filled");
        wait();
    }
    qu.offer(i); 
    System.out.println("Produced data "+i);
    notifyAll();
}

class Producer implements Runnable{

    @Override
    public void run() {
        for(int i=0; i<10; i++){
            try {
                produce(i);
            } catch (InterruptedException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }
    }
    
}

public class  Consumer implements Runnable  {

    @Override
    public void run() {
        // consume all elements from the queue
       try {
           for(int i=0; i<10; i++){
               consume();
           }
       } catch (InterruptedException e) {
        // TODO Auto-generated catch block
        e.printStackTrace();
       }
    }


}


}
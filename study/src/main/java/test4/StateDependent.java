package test4;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

// BlockingQueue
public class StateDependent {

    public static void main(String[] args) {
        BlockingQueue<String> queue = new LinkedBlockingQueue<>();

        new Thread(() -> {
            try {
                System.out.println("Retrieving the data");
                String item = queue.take(); // blocking until there is an element
                System.out.println("received data" + item);

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();

        // delay the main thread
        try {
            Thread.sleep(2000);
            System.out.println("add data: hello");
            queue.put("Hello");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

    }
}

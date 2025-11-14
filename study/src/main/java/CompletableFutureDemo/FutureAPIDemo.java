package CompletableFutureDemo;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class FutureAPIDemo {

    public static void main(String[] args) throws ExecutionException, InterruptedException, TimeoutException {

        FutureTask<String> futureTask = new FutureTask<String> (() -> {
            System.out.println(Thread.currentThread().getName() + "\t ----- come in");
           try { TimeUnit.SECONDS.sleep(20); } catch (InterruptedException e) {e.printStackTrace();}
           return "task over";
        });

        Thread t1 = new Thread(futureTask, "t1");
        t1.start();
        System.out.println(Thread.currentThread().getName() + "\t ---- doing another task");

        // System.out.println(futureTask.get()); // get是阻塞 I used obstructed
        // System.out.println(futureTask.get(3, TimeUnit.SECONDS));  // terminal program if the result is not return after 3 sec
        // System.out.println(Thread.currentThread().getName() + "\t ---- doing another task");

        // isDone
        while (true)
        {
            if (futureTask.isDone()) {
                System.out.println(futureTask.get());
                break;
            } else {
                try { TimeUnit.SECONDS.sleep(5); } catch (InterruptedException e) {e.printStackTrace();}
                System.out.println("processing...");
            }
        }
    }
}

/**
 * 1. Synchronous `get()` calls are blocking. They halt program execution until the result is available,
 * potentially causing delays if computation takes long. It's generally recommended to place them later in
 * code or use alternative patterns.
 *
 * 2. To avoid indefinite waiting, implement a timeout mechanism. Specify a maximum wait duration.
 * If the result isn't ready within this period, the call should automatically exit
 *
 */

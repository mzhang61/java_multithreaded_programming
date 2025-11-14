package CompletableFutureDemo;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

public class CompletableFutureFastDemo {

    public static void main(String[] args) throws ExecutionException, InterruptedException {

        CompletableFuture<String> playA = CompletableFuture.supplyAsync(() -> {
            System.out.println("A comes in");
            try { TimeUnit.SECONDS.sleep(3); } catch (InterruptedException e) { e.printStackTrace(); }
            return "playA";
        });

        CompletableFuture<String> playB = CompletableFuture.supplyAsync(() -> {
            System.out.println("B comes in");
            try { TimeUnit.SECONDS.sleep(1); } catch (InterruptedException e) { e.printStackTrace(); }
            return "playB";
        });

        // Whichever CompletableFuture finishes first, use its result to continue.
        CompletableFuture<String> result = playA.applyToEither(playB, f -> {
           return f + " is winner";
        });

        System.out.println(Thread.currentThread().getName() + "\t" + "-----: " + result.join());
    }
}

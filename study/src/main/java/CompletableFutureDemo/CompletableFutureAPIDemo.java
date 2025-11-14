package CompletableFutureDemo;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class CompletableFutureAPIDemo {
    public static void main(String[] args) throws ExecutionException, InterruptedException, TimeoutException {

        CompletableFuture<String> completableFuture = CompletableFuture.supplyAsync(() -> {
            try {
                TimeUnit.SECONDS.sleep(1);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return "abc";
        });
        // System.out.println(completableFuture.get());
        /* Wait for up to 2 seconds for the CompletableFuture to complete.
           If it completes within 2 seconds → return the result
           If not → ❌ throw TimeoutException. */
        // System.out.println(completableFuture.get(2L, TimeUnit.SECONDS)); //
        // System.out.println(completableFuture.join());
        // try { TimeUnit.SECONDS.sleep(5); } catch (InterruptedException e) { e.printStackTrace(); }
        // System.out.println(completableFuture.getNow("xxx"));

        // if completableFuture is finished return: false, abc. if not finished, it will return true, compleValue.
        System.out.println(completableFuture.complete("completeValue")+ "\t" + completableFuture.get());
    }
}

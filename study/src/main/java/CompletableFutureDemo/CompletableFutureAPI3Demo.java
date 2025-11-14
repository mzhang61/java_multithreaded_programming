package CompletableFutureDemo;

import java.util.concurrent.CompletableFuture;

public class CompletableFutureAPI3Demo {

    public static void main(String[] args)
    {
        /*
        CompletableFuture.supplyAsync(() -> {
            return 1;
        }).thenApply(f -> {
            return f + 2;
        }).thenApply(f -> {
            return f + 3;
        }).thenAccept(System.out::println);
         */
        // thenRun is runnable does not return a value
        // System.out.println(CompletableFuture.supplyAsync(() -> "resultA").thenRun(() -> {}).join());

        // thenApply returns a value
        /*
        System.out.println(
                CompletableFuture.supplyAsync(() -> "resultA")
                        .thenApply(r -> r)
                        .join()
        );

         */

        //  thenAccept(...) is used when you want to consume the result (e.g., print it), but not return anything.
        CompletableFuture.supplyAsync(() -> "resultA")
                .thenAccept(result -> System.out.println("Received: " + result));


    }
}

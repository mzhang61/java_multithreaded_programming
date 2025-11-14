package CompletableFutureDemo;

import java.util.concurrent.*;

public class CompletableFutureBuildDemo {

    public static void main(String[] args) throws ExecutionException, InterruptedException
        {
            /*
            // ForkJoinPool.commonPool-worker-1 thread name
            // runAsync() has no return value
            CompletableFuture<Void> completableFuture = CompletableFuture.runAsync(() -> {
                System.out.println(Thread.currentThread().getName());
                try { TimeUnit.SECONDS.sleep(1); } catch (InterruptedException e) { e.printStackTrace(); }
            });
            // return null
            System.out.println(completableFuture.get());
             */

            // thread pool, runAsync does not return values
            /*
            ExecutorService threadPool = Executors.newFixedThreadPool(3);
            CompletableFuture<Void> completableFuture = CompletableFuture.runAsync(() -> {
                System.out.println(Thread.currentThread().getName());
                try { TimeUnit.SECONDS.sleep(1); } catch (InterruptedException e) { e.printStackTrace(); }
            }, threadPool);
            // return null
            System.out.println(completableFuture.get());
            */

            // supplyAsync return values
            ExecutorService threadPool = Executors.newFixedThreadPool(3);
            CompletableFuture<String> completableFuture = CompletableFuture.supplyAsync(() -> {
                        System.out.println(Thread.currentThread().getName());
                        try { TimeUnit.SECONDS.sleep(1); } catch (InterruptedException e) { e.printStackTrace(); }
                        return "hello supplyAsync";
            }, threadPool);
            System.out.println(completableFuture.get());
            threadPool.shutdown();
        }
}

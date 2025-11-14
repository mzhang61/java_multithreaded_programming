package CompletableFutureDemo;

import java.util.concurrent.*;

public class CompletableFutureUseDemo {

    public static void main(String[] args) throws ExecutionException, InterruptedException {

        ExecutorService threadPool = Executors.newFixedThreadPool(3);
        // improving version of completableFuture, less obstructed and check.
        try {
            CompletableFuture.supplyAsync(() -> {
                System.out.println(Thread.currentThread().getName() + "---- come in");
                // ThreadLocalRandom generate random numbers, random will cause contention
                int result = ThreadLocalRandom.current().nextInt(10);
                try {
                    TimeUnit.SECONDS.sleep(1);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                System.out.println("----get the result after 1 sec: " + result);
                return result;
            }, threadPool).whenComplete((v, e) -> {
                if (e == null) {
                    System.out.println("----computation finished, updating system updateValue: " + v);
                }
            }).exceptionally(e -> {
                e.printStackTrace();
                System.out.println("exceptional case: " + e.getCause() + "\t" + e.getMessage());
                return null;
            });

            System.out.println(Thread.currentThread().getName() + "Thread is doing another task");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            threadPool.shutdown();
        }

        /*  don't use below. 原因：防止主线程提前结束，从而终止子线程（CompletableFuture 的任务）
        because supplyAsync() is Daemon Thread in default
            */
        // try {TimeUnit.SECONDS.sleep(3);} catch (InterruptedException e) {}

    }

    // demonstrate CompletableFuture can do the same task as FutureTask
    private static void future1() throws InterruptedException, ExecutionException {
        CompletableFuture<Integer> completableFuture = CompletableFuture.supplyAsync(() -> {
            System.out.println(Thread.currentThread().getName() + "---- come in");
            int result = ThreadLocalRandom.current().nextInt(10);
            try {
                TimeUnit.SECONDS.sleep(1);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("---- get result after 1 sec" + result);
            return result;
        });
        System.out.println(Thread.currentThread().getName() + " thread doing another task");
        System.out.println(completableFuture.get());
    }

}

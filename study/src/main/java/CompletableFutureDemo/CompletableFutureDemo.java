package CompletableFutureDemo;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

public class CompletableFutureDemo {

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        FutureTask<String> futureTask = new FutureTask<>(new MyThread3());

        Thread t1 = new Thread(futureTask, "t1");
        t1.start();

        System.out.println(futureTask.get());
    }

}

class MyThread3 implements Callable<String> {
    @Override
    public String call() throws Exception {
        System.out.println("----come in call()");
        return "hello callable";
    }
}
// no return value and no throw exception
class MyThread implements Runnable {
    @Override
    public void run() {

    }
}

// callable throws and has a return value.
class MyThread2 implements Callable<String> {

    @Override
    public String call() throws Exception {
        return "";
    }
}
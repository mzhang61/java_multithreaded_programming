package LockDemo;

import java.util.concurrent.locks.ReentrantLock;

public class FairAndUnfairLockDemo {

    public static void main(String[] args)
    {
        // false is unfair lock (default), true is fair lock, Invoked by the order
        ReentrantLock lock = new ReentrantLock();

        Runnable task = () -> {
            String threadName = Thread.currentThread().getName();
            for (int i = 0; i < 2; i++) {
                lock.lock();
                try {
                    System.out.println(threadName + " got the lock at " + System.currentTimeMillis());
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                } finally {
                    lock.unlock();
                }
            }
        };

        for (int i = 1; i <= 5; i++) {
            new Thread(task, "Thread-" + i).start();
        }
    }
}

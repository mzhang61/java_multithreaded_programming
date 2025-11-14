package base;

import java.util.concurrent.TimeUnit;

// two types of thread: Daemon thread or user thread
public class DaemonDemo {

    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            System.out.println(Thread.currentThread().getName() + "\t started " +
                    (Thread.currentThread().isDaemon() ? "Daemon Thread" : "User Thread"));
            while (true) {} // Keep the thread running indefinitely
        }, "t1");

        /* Since t1 is a daemon thread, once the main thread (user thread) finishes,
         the JVM will kill the daemon thread automatically. */
        t1.setDaemon(true); // ✅ Must be BEFORE start()
        t1.start();

        try {
            TimeUnit.SECONDS.sleep(3);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println(Thread.currentThread().getName() + "\t ---- end main thread");
    }
}
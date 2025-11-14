package LockDemo;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ReEntryLockDemo {

    public synchronized void m1()
    {
        System.out.println(Thread.currentThread().getName() + "\t come in");
        m2();
        System.out.println(Thread.currentThread().getName() + "\t ---end m1");
    }

    public synchronized void m2()
    {
        System.out.println(Thread.currentThread().getName() + "\t come in");
        m3();
    }

    static Lock lock = new ReentrantLock();

    public synchronized void m3()
    {
        System.out.println(Thread.currentThread().getName() + "\t come in");
    }

    public static void main(String[] args) {
        // reEntryM1();
        new Thread(() -> {
           lock.lock();
           try
           {
               System.out.println(Thread.currentThread().getName() + "\t -----outer layer invocation" );
               lock.lock();
               try {
                   System.out.println(Thread.currentThread().getName() + "\t -----inner layer invocation");
               } finally {
                   lock.unlock();
               }
           } finally {
               // because lock and unlock didn't match, so the second thread will never get the lock, in waiting state forever.
               lock.unlock(); // has to match with lock
           }
        }, "t1").start();

        new Thread(() -> {
            lock.lock();
            try
            {
                System.out.println(Thread.currentThread().getName() + "\t -----outer layer invocation");

            } finally {
                lock.unlock();
            }
        }, "t2").start();
    }

    private static void reEntryM1() {
        final Object object = new Object();

        new Thread(() -> {
            synchronized (object) {
                System.out.println(Thread.currentThread().getName() + "\t outer invocation");
                synchronized (object) {
                    System.out.println(Thread.currentThread().getName() + "\t middle layer invocation");
                    synchronized (object) {
                        System.out.println(Thread.currentThread().getName() + "\t inner invocation");
                    }
                }
            }
        }, "t1").start();
    }
}

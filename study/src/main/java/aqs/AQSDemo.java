package aqs;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public class AQSDemo {

    public static void main(String[] args) {
        ReentrantLock reentrantLock = new ReentrantLock();

        new Thread(() -> {
           reentrantLock.lock();
           try {
               System.out.println("-----come in A");
               try { TimeUnit.MINUTES.sleep(1);}catch (InterruptedException e) { e.printStackTrace(); }
           } finally {
               reentrantLock.unlock();
           }
        }, "A").start();

        new Thread(() -> {
            reentrantLock.lock();
            try {
                System.out.println("-----come in B");
            } finally {
                reentrantLock.unlock();
            }
        }, "B").start();

        new Thread(() -> {
            reentrantLock.lock();
            try {
                System.out.println("----come in B");
            } finally {
                reentrantLock.unlock();
            }
        }, "B").start();

        new Thread(() -> {
           reentrantLock.lock();
           try {
               System.out.println("-----come in C");
           } finally {
               reentrantLock.unlock();
           }
        }, "C").start();

        new Thread(() -> {
            reentrantLock.lock();
            try {

            } finally {
                reentrantLock.unlock();
            }
        }, "D").start();
    }
}

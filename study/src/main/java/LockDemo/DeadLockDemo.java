package LockDemo;

import java.util.concurrent.TimeUnit;

public class DeadLockDemo {

    public static void main(String[] args) {
        final Object objectA = new Object();
        final Object objectB = new Object();

        new Thread(() -> {
           synchronized (objectA) {
               System.out.println(Thread.currentThread().getName() + "\t I have lock A, getting lock B");
               try { TimeUnit.SECONDS.sleep(1); } catch (InterruptedException e) { e.printStackTrace(); }
               synchronized (objectB) {
                   System.out.println(Thread.currentThread().getName() + "\t got lock B");
               }
           }
        }, "A").start();

        new Thread(() -> {
           synchronized (objectB) {
               System.out.println(Thread.currentThread().getName() + "\t I have lock B, getting lock A");
               try { TimeUnit.SECONDS.sleep(1); } catch (InterruptedException e) {e.printStackTrace();}
               synchronized (objectA) {
                   System.out.println(Thread.currentThread().getName() + "\t got lock A");
               }
           }
        }, "B").start();
    }
}

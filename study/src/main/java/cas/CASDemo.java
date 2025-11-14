package cas;

import java.util.concurrent.atomic.AtomicInteger;

public class CASDemo {

    public static void main(String[] args) {
        AtomicInteger atomicInt = new AtomicInteger(5);

        boolean result1 = atomicInt.compareAndSet(5, 100);
        System.out.println("First update success? " + result1 + ", value = " + atomicInt.get());

        boolean result2 = atomicInt.compareAndSet(5, 200);
        System.out.println("Second update success? " + result2 + ", value = " + atomicInt.get());
    }
}

package AtomicDemo;

import java.util.concurrent.atomic.AtomicInteger;

// 原子操作，不能被打断。一次性完成。就像你往银行存钱，要么一次成功，要么啥都不发生，中间不能被别人插队。
public class AtomicExample {

    public static void main(String[] args) {

        AtomicInteger counter = new AtomicInteger(0);

        int newValue = counter.incrementAndGet();
        System.out.println("value: " + newValue);

        boolean updated = counter.compareAndSet(1, 10);
        System.out.println("updated: " + updated +", New Value: " + counter.get());
    }
}

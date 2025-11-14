package test4;

// private lock
public class MonitorPattern {

    private final Object myLock = new Object();
    private int count = 0;

    public void increment() {
        synchronized (myLock) {
            count++;
        }
    }

    public int getCount() {
        synchronized (myLock) {
            return count;
        }
    }

    public static void main(String[] args) {
        MonitorPattern mp = new MonitorPattern();
        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) mp.increment();
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) mp.increment();
        });
        t1.start();
        t2.start();

        try{
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("final count " + mp.getCount());
    }
}

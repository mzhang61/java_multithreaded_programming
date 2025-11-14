package readwritelock;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.StampedLock;

public class StampedLockTest {

    static class Point {
        private double x = 0, y = 0;
        private final StampedLock stampedLock = new StampedLock();

        // Write
        public void move(double deltaX, double deltaY) {
            long stamp = stampedLock.writeLock();
            try {
                x += deltaX;
                y += deltaY;
                System.out.println(Thread.currentThread().getName() + " moved to (" + x + ", " + y + ")");
            } finally {
                stampedLock.unlockWrite(stamp);
            }
        }

        // Optimistic Read
        public double distanceFromOrigin() {
            long stamp = stampedLock.tryOptimisticRead();
            double currentX = x;
            double currentY = y;

            if (!stampedLock.validate(stamp)) {
                // fallback to read lock
                stamp = stampedLock.readLock();
                try {
                    currentX = x;
                    currentY = y;
                } finally {
                    stampedLock.unlockRead(stamp);
                }
            }

            double dist = Math.sqrt(currentX * currentX + currentY * currentY);
            System.out.println(Thread.currentThread().getName() + " read distance: " + dist);
            return dist;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Point point = new Point();
        ExecutorService executor = Executors.newFixedThreadPool(5);

        // Writer
        executor.submit(() -> {
            for (int i = 0; i < 5; i++) {
                point.move(Math.random(), Math.random());
                try { TimeUnit.MILLISECONDS.sleep(300); } catch (InterruptedException e) { e.printStackTrace(); }
            }
        });

        // Readers
        for (int i = 0; i < 4; i++) {
            executor.submit(() -> {
                for (int j = 0; j < 10; j++) {
                    point.distanceFromOrigin();
                    try { TimeUnit.MILLISECONDS.sleep(200); } catch (InterruptedException e) { e.printStackTrace(); }
                }
            });
        }

        executor.shutdown();
        executor.awaitTermination(10, TimeUnit.SECONDS);
    }
}
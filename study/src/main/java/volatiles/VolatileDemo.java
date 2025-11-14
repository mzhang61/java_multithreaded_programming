package volatiles;

public class VolatileDemo {

    private static volatile boolean running = true;

    public static void main(String[] args) throws InterruptedException
    {
        Thread worker = new Thread(() -> {
            System.out.println("worker thread started");
            while (running) {
                System.out.println("running");
            }
            System.out.println("worker thread end");
        });

        worker.start();

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        running = false; // running is volatile , so it is visible when changed to false
        System.out.println("Main thread changed running to false");
    }


}

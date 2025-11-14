package test4;

public class Run {
    public static void main(String[] args) {
        try {
            MyThread thread = new MyThread();;
            thread.start();
            Thread.sleep(1000);
            thread.interrupt();
            System.out.println("stop1? = " + thread.interrupted());
            System.out.println("top2? =" + thread.interrupted());
        } catch (InterruptedException e) {
            System.out.println("main cathch");
            e.printStackTrace();
        }
        System.out.println("end!");
    }
}

package test4;

public class MyThread extends Thread{
    @Override
    public void run() {
        for (int i = 0; i < 5000000; i++) {
            System.out.println("i=" + (i + 1));
        }
    }
}

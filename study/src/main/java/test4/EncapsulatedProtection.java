package test4;

import java.util.HashSet;
import java.util.Set;

// lock data: others can't change. (synchronized)
public class EncapsulatedProtection {

    private final Set<String> names = new HashSet<>();

    public synchronized void addName(String name) {
        names.add(name);
    }

    public synchronized boolean contains(String name) {
        return names.contains(name);
    }

    public static void main(String[] args) {
        EncapsulatedProtection ep = new EncapsulatedProtection();

        Thread t1 = new Thread(() -> ep.addName("Tom"));
        Thread t2 = new Thread(() -> {
            try {Thread.sleep(100);} catch (Exception ignored) {}
            System.out.println("include Tom?" + ep.contains("Tom"));
        });

        t1.start();
        t2.start();
    }
}

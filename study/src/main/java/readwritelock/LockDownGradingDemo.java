package readwritelock;

import org.w3c.dom.ls.LSOutput;

import java.util.concurrent.locks.ReentrantReadWriteLock;

public class LockDownGradingDemo {

    public static void main(String[] args) {
        ReentrantReadWriteLock readWriteLock = new ReentrantReadWriteLock();

        ReentrantReadWriteLock.ReadLock readLock = readWriteLock.readLock();
        ReentrantReadWriteLock.WriteLock writeLock = readWriteLock.writeLock();

        readLock.lock();
        System.out.println("---reading");
        readLock.unlock();

        writeLock.lock();
        System.out.println("---write in");
        writeLock.unlock();
    }

}

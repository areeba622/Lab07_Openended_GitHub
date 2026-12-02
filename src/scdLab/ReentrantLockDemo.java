package scdLab;

import java.util.concurrent.locks.ReentrantLock;

class SharedCounter {

    private int count = 0;

    private final ReentrantLock lock = new ReentrantLock();

    public void increment() {

        // Acquire the lock
        lock.lock();

        try {

            count++;

            System.out.println(
                Thread.currentThread().getName()
                + " incremented count to: " + count
            );

        } finally {

            // Always release the lock
            lock.unlock();
        }
    }

    public int getCount() {
        return count;
    }
}

public class ReentrantLockDemo {

    public static void main(String[] args) {

        SharedCounter counter = new SharedCounter();

        Thread t1 = new Thread(() -> {

            for (int i = 0; i < 5; i++) {
                counter.increment();
            }

        }, "Thread-1");

        Thread t2 = new Thread(() -> {

            for (int i = 0; i < 5; i++) {
                counter.increment();
            }

        }, "Thread-2");

        t1.start();
        t2.start();

        try {

            t1.join();
            t2.join();

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
        }

        System.out.println("Final Counter: " + counter.getCount());
    }
}

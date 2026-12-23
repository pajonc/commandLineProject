package com.chrzanop.coding.leetcode.concurrency;

import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;

public class H20_Semaphore {

    public static void main(String[] args) throws InterruptedException {

        H20_Semaphore h20 = new H20_Semaphore();

        Runnable releaseHydrogen = () -> System.out.print("H");
        Runnable releaseOxygen = () -> System.out.print("O");

        Thread[] threads = new Thread[3];

        threads[0] = new Thread(() -> {
            try {
                for (int i = 0; i < 2; i++) {
                    h20.hydrogen(releaseHydrogen);
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        threads[1] = new Thread(() -> {
            try {
                for (int i = 0; i < 2; i++) {
                    h20.hydrogen(releaseHydrogen);
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        threads[2] = new Thread(() -> {
            try {
                for (int i = 0; i < 2; i++) {
                    h20.oxygen(releaseOxygen);
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        for (Thread t : threads) t.start();   // start order doesn't matter
        for (Thread t : threads) t.join();

    }

    private Semaphore mutex = new Semaphore(1);
    private Semaphore oxygen = new Semaphore(0);
    private Semaphore hydrogen = new Semaphore(0);

    private int oWaiting = 0;
    private int hWaiting = 0;

    private AtomicInteger bonded = new AtomicInteger(0);


    public H20_Semaphore() {
    }


    public void hydrogen(Runnable releaseHydrogen) throws InterruptedException {
        mutex.acquireUninterruptibly();
        hWaiting++;
        if (oWaiting > 0 && hWaiting >= 2) {
            hWaiting -= 2;
            oWaiting -= 1;
            oxygen.release(1);
            hydrogen.release(2);
        } else {
            mutex.release();
        }
        hydrogen.acquireUninterruptibly();
        // releaseHydrogen.run() outputs "H". Do not change or remove this line.
        releaseHydrogen.run();
        releaseMutexConditionally();


    }

    public void oxygen(Runnable releaseOxygen) throws InterruptedException {
        mutex.acquireUninterruptibly();
        oWaiting++;
        if (hWaiting >= 2) {
            hWaiting -= 2;
            oWaiting -= 1;
            oxygen.release(1);
            hydrogen.release(2);
        } else {
            mutex.release();
        }

        oxygen.acquireUninterruptibly();
        // releaseOxygen.run() outputs "O". Do not change or remove this line.
        releaseOxygen.run();
        releaseMutexConditionally();
    }

    void releaseMutexConditionally() {
        if (bonded.incrementAndGet() == 3) {
            bonded.set(0);
            mutex.release();
        }
    }

}

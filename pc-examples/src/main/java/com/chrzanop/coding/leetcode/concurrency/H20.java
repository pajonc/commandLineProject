package com.chrzanop.coding.leetcode.concurrency;

import java.util.HashMap;
import java.util.concurrent.Semaphore;

public class H20 {

    public static void main(String[] args) throws InterruptedException {

        H20 h20 = new H20();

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

    private Semaphore oxygen = new Semaphore(0);
    private Semaphore hydrogen = new Semaphore(2);


    public H20() {
    }

    public void hydrogen(Runnable releaseHydrogen) throws InterruptedException {
        hydrogen.acquire();
        // releaseHydrogen.run() outputs "H". Do not change or remove this line.
        releaseHydrogen.run();
        if (hydrogen.availablePermits() == 0) oxygen.release();
    }

    public void oxygen(Runnable releaseOxygen) throws InterruptedException {
        oxygen.acquire();
        // releaseOxygen.run() outputs "O". Do not change or remove this line.
        releaseOxygen.run();
        hydrogen.release(2);
    }

}

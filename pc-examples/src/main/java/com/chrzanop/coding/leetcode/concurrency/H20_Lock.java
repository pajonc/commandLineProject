package com.chrzanop.coding.leetcode.concurrency;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class H20_Lock {

    private ReentrantLock lock = new ReentrantLock();

    private Condition cond = lock.newCondition();

    private int hWaiting = 0;   // hydrogens that have arrived but are not yet assigned to a molecule
    private int oWaiting = 0;   // oxygens that have arrived but are not yet assigned to a molecule
    private int hSlots = 0;     // reserved hydrogen slots in the molecule currently forming
    private int oSlots = 0;     // reserved oxygen slots in the molecule currently forming
    private int unbonded = 0;   // members of the current molecule that have not finished bonding


    // Caller must hold lock. Form a molecule only when no other
    // molecule is still bonding and enough threads are waiting.
    private void tryFormMolecule() {
        if (unbonded == 0 && oWaiting >= 1 && hWaiting >= 2) {
            System.out.println("Inside tryFormMolecule");
            oWaiting -= 1;
            hWaiting -= 2;
            oSlots = 1;
            hSlots = 2;
            unbonded = 3;
            cond.signalAll();
        }
    }

    private void passBarrier(boolean isOxygen, Runnable bond) throws InterruptedException {
        lock.lock();
        try {
            if (isOxygen) {
                oWaiting++;
            } else {
                hWaiting++;
            }
            tryFormMolecule();

            // Wait until this thread has been assigned a slot in a molecule.
            while (true) {
                if (isOxygen && oSlots > 0) {
                    oSlots--;
                    break;
                }
                if (!isOxygen && hSlots > 0) {
                    hSlots--;
                    break;
                }
                cond.await();
            }
        } finally {
            lock.unlock();
        }

        // Bond outside the lock so the other two members can proceed.
        bond.run();

        lock.lock();
        try {
            unbonded--;
            if (unbonded == 0) {
                // This molecule is finished; the next one may now form.
                tryFormMolecule();
                cond.signalAll();
            }
        } finally {
            lock.unlock();
        }
    }


    public void hydrogen(Runnable releaseHydrogen) throws InterruptedException {
        // releaseHydrogen.run() outputs "H". Do not change or remove this line.
        passBarrier(false, releaseHydrogen);
    }

    public void oxygen(Runnable releaseOxygen) throws InterruptedException {
        // releaseOxygen.run() outputs "O". Do not change or remove this line.
        passBarrier(true, releaseOxygen);
    }

    public static void main(String[] args) throws InterruptedException {
        H20_Lock h2o = new H20_Lock();
        Thread[] threads = new Thread[6];

        for (int i = 0; i < 4; i++) {
            threads[i] = new Thread(() -> {
                try {
                    h2o.hydrogen(() -> System.out.println("H bonds - " + Thread.currentThread()));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }
        for (int i = 4; i < 6; i++) {
            threads[i] = new Thread(() -> {
                try {
                    h2o.oxygen(() -> System.out.println("O bonds- " + Thread.currentThread()));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        for (Thread t : threads) t.start();
        for (Thread t : threads) t.join();
    }
}

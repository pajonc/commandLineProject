package com.chrzanop.coding.leetcode.concurrency;

import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.IntConsumer;

public class PrintZeroEvenOddWithLock {

    public static void main(String[] args) throws InterruptedException {
        PrintZeroEvenOddWithLock zeroEvenOdd = new PrintZeroEvenOddWithLock(7);

        IntConsumer intConsumer = value -> System.out.println(value);

        Thread[] threads = new Thread[3];
        threads[0] = new Thread(() -> {
            try {
                zeroEvenOdd.zero(intConsumer);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });
        threads[1] = new Thread(() -> {
            try {
                zeroEvenOdd.even(intConsumer);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });
        threads[2] = new Thread(() -> {
            try {
                zeroEvenOdd.odd(intConsumer);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        for (Thread t : threads) t.start();   // start order doesn't matter
        for (Thread t : threads) t.join();
    }

    private final int n;
    private final ReentrantLock lock = new ReentrantLock();
    private final Condition zeroTurn = lock.newCondition();
    private final Condition oddTurn = lock.newCondition();
    private final Condition evenTurn = lock.newCondition();
    private boolean zeroCanPrint = true; // zero goes first
    private int next = 1;                // next number to print, 1..n

    public PrintZeroEvenOddWithLock(int n) {
        this.n = n;
    }

    public void zero(IntConsumer printNumber) throws InterruptedException {
        for (int i = 1; i <= n; i++) {
            lock.lock();
            try {
                while (!zeroCanPrint) {
                    zeroTurn.await();
                }
                printNumber.accept(0);
                zeroCanPrint = false;
                // Wake the thread that prints the next number
                if (next % 2 == 1) {
                    oddTurn.signal();
                } else {
                    evenTurn.signal();
                }
            } finally {
                lock.unlock();
            }
        }
    }

    public void even(IntConsumer printNumber) throws InterruptedException {
        for (int i = 2; i <= n; i += 2) {
            lock.lock();
            try {
                while (zeroCanPrint || next % 2 != 0) {
                    evenTurn.await();
                }
                printNumber.accept(next);
                next++;
                zeroCanPrint = true;
                zeroTurn.signal();
            } finally {
                lock.unlock();
            }
        }
    }

    public void odd(IntConsumer printNumber) throws InterruptedException {
        for (int i = 1; i <= n; i += 2) {
            lock.lock();
            try {
                while (zeroCanPrint || next % 2 != 1) {
                    oddTurn.await();
                }
                printNumber.accept(next);
                next++;
                zeroCanPrint = true;
                zeroTurn.signal();
            } finally {
                lock.unlock();
            }
        }
    }
}

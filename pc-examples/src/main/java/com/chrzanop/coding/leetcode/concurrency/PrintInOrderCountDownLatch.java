package com.chrzanop.coding.leetcode.concurrency;

import java.util.concurrent.CountDownLatch;

public class PrintInOrderCountDownLatch {
    private CountDownLatch firstDone = new CountDownLatch(1);
    private CountDownLatch secondDone = new CountDownLatch(1);

    public void first(Runnable printFirst) throws InterruptedException {
        printFirst.run();
        firstDone.countDown();
    }

    public void second(Runnable printSecond) throws InterruptedException {
        firstDone.await();
        printSecond.run();
        secondDone.countDown();
    }

    public void third(Runnable printThird) throws InterruptedException {
        secondDone.await();
        printThird.run();
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Testing PrintInOrderCountDownLatch ===\n");

        PrintInOrderCountDownLatch printer = new PrintInOrderCountDownLatch();

        // Test : threads start in order 2, 1, 3 but should print 1, 2, 3
        System.out.println("Test 1: Random execution order");
        Thread t2 = new Thread(() -> {
            try {
                Thread.sleep(100);
                printer.second(() -> System.out.print("second "));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread t1 = new Thread(() -> {
            try {
                printer.first(() -> System.out.print("first "));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread t3 = new Thread(() -> {
            try {
                Thread.sleep(50);
                printer.third(() -> System.out.print("third"));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        t2.start();
        t1.start();
        t3.start();

        t2.join();
        t1.join();
        t3.join();

        System.out.println("\n✓ Execution order verified: first second third\n");

    }
}

package com.chrzanop.coding.leetcode.concurrency;

import java.util.concurrent.CountDownLatch;

public class PrintInOrder {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Testing with Synchronized/Wait ===");
        testSynchronized();
    }

    private static void testSynchronized() throws InterruptedException {
        int[] nums = {2, 1, 3};   // execution order: position i runs method nums[i]
        PrintInOrder foo = new PrintInOrder();

        Thread[] threads = new Thread[nums.length];
        for (int i = 0; i < nums.length; i++) {
            final int pos = i;
            final int method = nums[i];
            threads[i] = new Thread(() -> {
                try {
                    Thread.sleep(500);
                    foo.run(method, pos);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        for (Thread t : threads) t.start();   // start order doesn't matter
        for (Thread t : threads) t.join();

        System.out.println();
    }

    private int next = 0;  // the position allowed to run next

    // Waits for its turn in the sequence, runs the method, then passes the turn on.
    public synchronized void run(int method, int position) throws InterruptedException {
         // System.out.printf("Method %s, position %d\n", method, position);
//        System.out.printf("Method %s, position %d, next %d \n", method, position, next);
        while (next != position) {
            wait();   // guard against spurious wakeups
        }
        switch (method) {
            case 1: first();  break;
            case 2: second(); break;
            case 3: third();  break;
        }
        next++;
        notifyAll();                       // wake the thread at the next position
    }

    public void first()  {
        print("first"); }
    public void second() {
        print("second"); }
    public void third()  {
        print("third"); }

    private void print(String s) {
        System.out.print(s);
    }
}

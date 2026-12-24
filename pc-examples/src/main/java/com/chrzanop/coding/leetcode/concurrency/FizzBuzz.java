package com.chrzanop.coding.leetcode.concurrency;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.IntConsumer;

class FizzBuzz {

    public static void main(String[] args) throws InterruptedException {

        FizzBuzz fizzBuzz = new FizzBuzz(15);

        Thread[] threads = new Thread[4];


        threads[0] = new Thread(() -> {
            try {
                fizzBuzz.fizz(() -> System.out.println("fizz"));
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        threads[1] = new Thread(() -> {
            try {
                fizzBuzz.buzz(() -> System.out.println("buzz"));
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        threads[2] = new Thread(() -> {
            try {
                fizzBuzz.fizzbuzz(() -> System.out.println("fizzbuzz"));
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        threads[3] = new Thread(() -> {
            try {
                fizzBuzz.number((x) -> System.out.println(x));
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        for (Thread t : threads) t.start();   // start order doesn't matter
        for (Thread t : threads) t.join();
    }

    private final int n;
    private int current = 1;

    private final ReentrantLock lock = new ReentrantLock();
    private final Condition condNumber = lock.newCondition();
    private final Condition condFizz = lock.newCondition();
    private final Condition condBuzz = lock.newCondition();
    private final Condition condFizzBuzz = lock.newCondition();

    public FizzBuzz(int n) {
        this.n = n;
    }

    // Thread A: prints "fizz"
    public void fizz(Runnable printFizz) throws InterruptedException {
        lock.lock();
        try {
            while (current <= n) {
                if (!isFizz(current)) {
                    condFizz.await();
                    continue;
                }
                printFizz.run();
                advance();
            }
        } finally {
            lock.unlock();
        }
    }

    // Thread B: prints "buzz"
    public void buzz(Runnable printBuzz) throws InterruptedException {
        lock.lock();
        try {
            while (current <= n) {
                if (!isBuzz(current)) {
                    condBuzz.await();
                    continue;
                }
                printBuzz.run();
                advance();
            }
        } finally {
            lock.unlock();
        }
    }

    // Thread C: prints "fizzbuzz"
    public void fizzbuzz(Runnable printFizzBuzz) throws InterruptedException {
        lock.lock();
        try {
            while (current <= n) {
                if (!isFizzBuzz(current)) {
                    condFizzBuzz.await();
                    continue;
                }
                printFizzBuzz.run();
                advance();
            }
        } finally {
            lock.unlock();
        }
    }

    // Thread D: prints numbers
    public void number(IntConsumer printNumber) throws InterruptedException {
        lock.lock();
        try {
            while (current <= n) {
                if (!isNumber(current)) {
                    condNumber.await();
                    continue;
                }
                printNumber.accept(current);
                advance();
            }
        } finally {
            lock.unlock();
        }
    }

    // Called while holding the lock. Advances to the next number and
    // wakes the thread responsible for it (or all threads at the end).
    private void advance() {
        current++;
        if (current > n) {
            condFizz.signalAll();
            condBuzz.signalAll();
            condFizzBuzz.signalAll();
            condNumber.signalAll();
            return;
        }
        if (isFizzBuzz(current)) {
            condFizzBuzz.signal();
        } else if (isFizz(current)) {
            condFizz.signal();
        } else if (isBuzz(current)) {
            condBuzz.signal();
        } else {
            condNumber.signal();
        }
    }

    private boolean isFizzBuzz(int i) { return i % 15 == 0; }
    private boolean isFizz(int i)     { return i % 3 == 0 && i % 5 != 0; }
    private boolean isBuzz(int i)     { return i % 5 == 0 && i % 3 != 0; }
    private boolean isNumber(int i)   { return i % 3 != 0 && i % 5 != 0; }
}

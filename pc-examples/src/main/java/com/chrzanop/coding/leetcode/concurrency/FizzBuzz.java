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

    private int n;

    private ReentrantLock lock = new ReentrantLock();
    private Condition fizzCondition = lock.newCondition();
    private Condition buzzCondition = lock.newCondition();
    private Condition fizzBuzzCondition = lock.newCondition();
    private Condition numberCondition = lock.newCondition();
    private AtomicInteger next = new AtomicInteger(1);

    public FizzBuzz(int n) {
        this.n = n;
    }

    // printFizz.run() outputs "fizz".
    public void fizz(Runnable printFizz) throws InterruptedException {

        for (int i = 1; i <= 15; i++) {
            lock.lock();
            try {
                if (next.get() > 15) {
                    fizzBuzzCondition.signalAll();
                    buzzCondition.signalAll();
                    numberCondition.signalAll();
                    break;
                }
                while (true) {
                    if (next.get() > n) {
                        break;
                    }
                    if (next.get() % 3 == 0 && next.get() % 5 != 0) {
                        // "fizz"
                        break;
                    }
                    if (next.get() % 3 == 0 && next.get() % 5 == 0) {
                        // "fizzbuzz"
                        fizzBuzzCondition.signalAll();
                    } else if (next.get() % 5 == 0 && next.get() % 3 != 0) {
                        // "buzz"
                        buzzCondition.signalAll();
                    } else {
                        // i
                        numberCondition.signalAll();
                    }
                    fizzCondition.await();
                }
                if (next.get() <= n) {
                    printFizz.run();
                    next.incrementAndGet();

                    if (next.get() % 3 == 0 && next.get() % 5 == 0) {
                        // fizzbuzz
                        fizzBuzzCondition.signalAll();
                    } else if (next.get() % 3 == 0) {
                        // fizz
                        fizzCondition.signalAll();
                    } else if (next.get() % 5 == 0) {
                        // buzz
                        buzzCondition.signalAll();
                    } else {
                        // i
                        numberCondition.signalAll();
                    }
                }


            } finally {
                lock.unlock();
            }
        }

    }

    // printBuzz.run() outputs "buzz".
    public void buzz(Runnable printBuzz) throws InterruptedException {

        for (int i = 1; i <= 15; i++) {
            lock.lock();
            try {
                if (next.get() > 15) {
                    fizzBuzzCondition.signalAll();
                    fizzCondition.signalAll();
                    numberCondition.signalAll();
                    break;
                }

                while (true) {
                    if (next.get() > n) {
                        break;
                    }
                    if (next.get() % 5 == 0 && next.get() % 3 != 0) {
                        // "buzz"
                        break;
                    }
                    if (next.get() % 3 == 0 && next.get() % 5 == 0) {
                        // "fizzbuzz"
                        fizzBuzzCondition.signalAll();
                    } else if (next.get() % 3 == 0 && next.get() % 5 != 0) {
                        // "fizz"
                        fizzCondition.signalAll();
                    } else {
                        // i
                        numberCondition.signalAll();
                    }
                    buzzCondition.await();
                }
                if (next.get() <= n) {
                    printBuzz.run();
                    next.incrementAndGet();

                    if (next.get() % 3 == 0 && next.get() % 5 == 0) {
                        // fizzbuzz
                        fizzBuzzCondition.signalAll();
                    } else if (next.get() % 3 == 0) {
                        // fizz
                        fizzCondition.signalAll();
                    } else if (next.get() % 5 == 0) {
                        // buzz
                        buzzCondition.signalAll();
                    } else {
                        // i
                        numberCondition.signalAll();
                    }
                }
            } finally {
                lock.unlock();
            }
        }


    }

    // printFizzBuzz.run() outputs "fizzbuzz".
    public void fizzbuzz(Runnable printFizzBuzz) throws InterruptedException {

        for (int i = 1; i <= 15; i++) {
            lock.lock();
            try {
                if (next.get() > 15) {
                    fizzCondition.signalAll();
                    buzzCondition.signalAll();
                    numberCondition.signalAll();
                    break;
                }

                while (true) {
                    if (next.get() > n) {
                        break;
                    }
                    if (next.get() % 3 == 0 && next.get() % 5 == 0) {
                        // "fizzbuzz"
                        break;
                    }
                    if (next.get() % 3 == 0 && next.get() % 5 != 0) {
                        // "fizz"
                        fizzCondition.signalAll();
                    } else if (next.get() % 5 == 0 && next.get() % 3 != 0) {
                        // "buzz"
                        buzzCondition.signalAll();
                    } else {
                        // i
                        numberCondition.signalAll();
                    }
                    fizzBuzzCondition.await();
                }
                if (next.get() <= n) {
                    printFizzBuzz.run();
                    next.incrementAndGet();

                    if (next.get() % 3 == 0 && next.get() % 5 == 0) {
                        // fizzbuzz
                        fizzBuzzCondition.signalAll();
                    } else if (next.get() % 3 == 0) {
                        // fizz
                        fizzCondition.signalAll();
                    } else if (next.get() % 5 == 0) {
                        // buzz
                        buzzCondition.signalAll();
                    } else {
                        // i
                        numberCondition.signalAll();
                    }
                }

            } finally {
                lock.unlock();
            }
        }


    }

    // printNumber.accept(x) outputs "x", where x is an integer.
    public void number(IntConsumer printNumber) throws InterruptedException {

        for (int i = 1; i <= 15; i++) {
            lock.lock();
            try {
                if (next.get() > 15) {
                    fizzBuzzCondition.signalAll();
                    fizzCondition.signalAll();
                    buzzCondition.signalAll();
                    break;
                }

                while (true) {
                    if (next.get() > n) {
                        break;
                    }
                    if (next.get() % 3 == 0 && next.get() % 5 == 0) {
                        fizzBuzzCondition.signalAll();
                    } else if (next.get() % 3 == 0) {
                        fizzCondition.signalAll();
                    } else if (next.get() % 5 == 0) {
                        buzzCondition.signalAll();
                    } else {
                        // i
                        break;
                    }
                    numberCondition.await();
                }
                if (next.get() <= n) {
                    printNumber.accept(next.get());
                    next.incrementAndGet();

                    if (next.get() % 3 == 0 && next.get() % 5 == 0) {
                        // fizzbuzz
                        fizzBuzzCondition.signalAll();
                    } else if (next.get() % 3 == 0) {
                        // fizz
                        fizzCondition.signalAll();
                    } else if (next.get() % 5 == 0) {
                        // buzz
                        buzzCondition.signalAll();
                    } else {
                        // i
                        numberCondition.signalAll();
                    }
                }
            } finally {
                lock.unlock();
            }
        }
    }


    private boolean isFizzBuzz(int i) { return i % 15 == 0; }
    private boolean isFizz(int i)     { return i % 3 == 0 && i % 5 != 0; }
    private boolean isBuzz(int i)     { return i % 5 == 0 && i % 3 != 0; }
    private boolean isNumber(int i)   { return i % 3 != 0 && i % 5 != 0; }


}

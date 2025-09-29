package com.company.ThreadLearning;

public class NoLockExample {
    private static int counter = 0;

    public static void main(String[] args) {
        Thread t1 = new Thread(() -> incrementCounter());
        Thread t2 = new Thread(() -> incrementCounter());

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            /* 忽略 */
        }

        System.out.println("Final counter: " + counter);
    }

    private static void incrementCounter() {
        for (int i = 0; i < 1000; i++) {
            counter++; // 无锁，直接操作共享变量
        }
    }
}
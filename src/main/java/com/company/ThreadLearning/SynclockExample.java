package com.company.ThreadLearning;

public class SynclockExample {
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
            throw new RuntimeException(e);
        }
        System.out.println(counter);
    }

    private static synchronized void incrementCounter() {
        for (int i = 0; i < 1000; i++) {
            counter++;
        }
    }


}

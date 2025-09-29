package com.company.ThreadLearning;

import java.util.concurrent.Semaphore;

public class SemaphoreTest {
    private static final Semaphore semaphore = new Semaphore(2);
    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            final int id=1;
            new Thread(()->accessResource(id));

        }
    }

    private static void accessResource(int id) {
        try {
            System.out.println("Thread " + id + " access resource");
            semaphore.acquire();
            System.out.println("  Thread \" + id + \" acquired permit, accessing resource ");
            Thread.sleep(1000);
        } catch (InterruptedException e) {}finally {
            System.out.println("Thread " + id + " releasing permit");
            semaphore.release();
        }
    }
}


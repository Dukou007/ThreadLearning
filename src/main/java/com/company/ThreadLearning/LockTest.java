package com.company.ThreadLearning;

public class LockTest {
    public static void main(String[] args) {
        Object lock = new Object();
        Thread producer= new Thread(()->{
            synchronized (lock){
                System.out.println("producer start....................");
                try {
                    Thread.sleep(1000);
                    lock.notify();
                    System.out.println("producer end...................");
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

            }
        });
        Thread consumer= new Thread(()->{
            synchronized (lock){
                System.out.println("consumer start...................."
                +Thread.currentThread().getName());
                try {
                    lock.wait();
                    System.out.println("consumer end...................");
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        consumer.start();
        producer.start();

    }
}

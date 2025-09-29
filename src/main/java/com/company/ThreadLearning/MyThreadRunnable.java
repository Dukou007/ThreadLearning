package com.company.ThreadLearning;

public class MyThreadRunnable implements Runnable{
    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName());
    }

    public static void main(String[] args) {
        Thread thread = new Thread(new MyThreadRunnable());
        thread.start();
        System.out.println(Thread.currentThread().getName());
    }
}

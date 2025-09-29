package com.company.ThreadLearning;

public class ThreadExample {
    public static void main(String[] args) {
        Thread threadA = new Thread(() -> {
            try {
                System.out.println("线程 A 开始休眠，当前线程：" + Thread.currentThread().getName());
                Thread.sleep(1000);
                System.out.println("完成");
            } catch (InterruptedException e) {
                System.out.println("线程 A 被中断，当前线程：" + Thread.currentThread().getName());
            }
        }, "Thread-A");

        Thread threadB = new Thread(() -> {
            try {
                threadA.join();
                System.out.println("线程 A 已完成，当前线程：" + Thread.currentThread().getName());
            } catch (InterruptedException e) {
                System.out.println("线程 B 被中断，当前线程：" + Thread.currentThread().getName());
            }
        }, "Thread-B");

        threadA.start();
        threadB.start();

        try {
            System.out.println("主线程即将休眠，当前线程：" + Thread.currentThread().getName());
            Thread.sleep(500); // 主线程休眠
            System.out.println("主线程尝试中断线程 A，当前线程：" + Thread.currentThread().getName());
            threadA.interrupt();
        } catch (InterruptedException e) {
            System.out.println("主线程被中断，当前线程：" + Thread.currentThread().getName());
        }
    }
}
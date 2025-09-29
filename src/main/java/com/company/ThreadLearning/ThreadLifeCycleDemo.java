package com.company.ThreadLearning;

public class ThreadLifeCycleDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(() -> {
            try {
                System.out.println("线程 t1 开始运行");
                Thread.sleep(2000); // 模拟耗时操作
                System.out.println("线程 t1 结束");
            } catch (InterruptedException e) {
                System.out.println("线程 t1 被中断");
            }
        });

        t1.start();
        t1.join(); // 主线程等待 t1 完成
        System.out.println("主线程继续执行");
    }
}
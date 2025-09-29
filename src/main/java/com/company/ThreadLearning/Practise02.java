package com.company.ThreadLearning;

public class Practise02 {
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            try {
            System.out.println("start ............");
                Thread.sleep(1000);
                System.out.println("end............");
            } catch (InterruptedException e) {
                System.out.println("interrupt t1");
                throw new RuntimeException(e);
            }

        });
        Thread t2 = new Thread(() -> {
            try {
                t1.join();
                System.out.println("t1 finish");
            } catch (InterruptedException e) {

                throw new RuntimeException(e);
            }
            System.out.println("t2..finish");
        });
        t1.start();
        t2.start();
        try {
            Thread.sleep(500); // 等待 0.5 秒，确保线程 A 在休眠
            System.out.println("主线程尝试中断线程 t1");
            t1.interrupt(); // 中断线程 A
        } catch (InterruptedException e) {
            System.out.println("主线程被中断");
        }
    }
}

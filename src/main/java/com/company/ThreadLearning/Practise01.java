package com.company.ThreadLearning;

public class Practise01 {
    public static void main(String[] args) {
        Thread oddThread = new Thread(new OddPrinter());
        Thread evenThread = new Thread(new EvenPrinter());
        oddThread.start();
        evenThread.start();
    }

}

class OddPrinter extends Thread {
    @Override
    public void run() {
        for (int i = 1; i < 10; i++) {
            if (i % 2 != 0) {
                System.out.println(i);
            }
        }
    }
}

class EvenPrinter extends Thread {
    @Override
    public void run() {
        for (int i = 1; i < 10; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }
    }
}
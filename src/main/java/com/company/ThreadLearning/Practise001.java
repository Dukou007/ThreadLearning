package com.company.ThreadLearning;

public class Practise001 {
    public static void main(String[] args) {
        Thread t1 = new Thread(new RunnableOddPrinter());
        Thread t2 = new Thread(new RunnableEvenprinter());
        t1.start();
        t2.start();

    }

    private static class RunnableOddPrinter implements Runnable {
        @Override
        public void run() {
            for (int i = 1; i <10 ; i++) {
                if(i%2!=0){
                    System.out.println(i);
                }
            }
        }
    }

    private static class RunnableEvenprinter implements Runnable {
        @Override
        public void run() {
            for (int i = 1; i <10 ; i++) {
                if(i%2==0){
                    System.out.println(i);
                }
            }
        }
    }
}

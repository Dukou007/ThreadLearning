package com.company.ThreadLearning;

import java.util.concurrent.RecursiveTask;

public class FibonacciJob extends RecursiveTask<Long> {
    private static int i;
    private static final int THRESHOLD = 10;

    public FibonacciJob(int i) {
        this.i = i;
    }

    @Override
    protected Long compute() {
        if (i < THRESHOLD) {
            return computeFibonacci(i);
        }else {
            FibonacciJob left= new FibonacciJob(i-1);
            FibonacciJob right= new FibonacciJob(i-2);
            left.fork();
            Long rightResult = right.compute();
            Long leftResult = left.join();
            return leftResult + rightResult;
        }
    }

    private Long computeFibonacci(int i) {
        if (i <= 1) {
            return (long) i;
        } else {
            return computeFibonacci(i - 1) + computeFibonacci(i - 2);
        }
    }
}

package org.example;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int parties = 3;
        CyclicBarrier barrier = new CyclicBarrier(parties,
                ()-> System.out.println("All threads reached barrier. Proceeding together."));

        for (int i = 1; i <= parties; i++) {
            int id = i;

            new Thread(()-> {
                try {
                    System.out.println("Thread "+ id + " doing work");
                    Thread.sleep(1000 * id);
                    System.out.println("Thread " +id+ " is waiting at the barrier");
                    barrier.await();
                    System.out.println("Thread " +id+ " passed barrier");

                } catch (Exception e) {
                    throw new RuntimeException(e);
                }

            }).start();
        }
    }
}
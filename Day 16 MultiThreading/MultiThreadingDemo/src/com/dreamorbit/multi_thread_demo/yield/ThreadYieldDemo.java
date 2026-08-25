package com.dreamorbit.multi_thread_demo.yield;

public class ThreadYieldDemo {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Main Started");
        Thread t1 = new Thread(()-> {
            System.out.println("Thread 1 Started");
            for (int i = 0; i <5; i++){
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println(Thread.currentThread().getName()+" "+i +"th time");
            }
            System.out.println("Thread 1 Ended");
        }, "Thread 1");
        t1.start();

        Thread t2 = new Thread(()-> {
            System.out.println("Thread 2 Started");
            for (int i = 0; i <5; i++){
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println(Thread.currentThread().getName()+" "+i +"th time");
                if(i==2){
                    Thread.yield();
                }
            }
            System.out.println("Thread 2 Ended");
        }, "Thread 2");
        t2.start();

        Thread t3 = new Thread(()-> {
            System.out.println("Thread 3 Started");
            for (int i = 0; i <5; i++){
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println(Thread.currentThread().getName()+" "+i +"th time");
                if(i==2){
                    Thread.yield();
                }
            }
            System.out.println("Thread 3 Ended");
        }, "Thread 3");
        t3.start();
        System.out.println("Main Ended");

    }
}
//class MyThread extends Thread{
//    @Override
//    public void run() {
//        setDaemon(true);
//    }
//}

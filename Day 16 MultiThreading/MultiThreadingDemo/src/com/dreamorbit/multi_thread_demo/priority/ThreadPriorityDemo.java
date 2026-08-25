package com.dreamorbit.multi_thread_demo.priority;

public class ThreadPriorityDemo {
    public static void main(String[] args) {
        MyThread t1 =new MyThread();
        t1.setPriority(Thread.MIN_PRIORITY);
        t1.setName("Thread 1");

        MyThread t2 = new MyThread();
        t2.setPriority(Thread.MIN_PRIORITY);
        t2.setName("Thread 2");

        MyThread t3 = new MyThread();
        t3.setPriority(Thread.MAX_PRIORITY);
        t3.setName("Thread 3");

        t1.start();
        t2.start();
        t3.start();
    }
}
class MyThread extends Thread{
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println(currentThread().getName() +" for "+ i+"th time");
            try {
                sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
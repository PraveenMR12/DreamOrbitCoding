package com.dreamorbit.multi_thread_demo;

public class MultiThreadDemo {
    public static void main(String[] args) {
        System.out.println("Thread name : "+ Thread.currentThread().getName());
        Thread.currentThread().setName("thread1");
        System.out.println("Thread name : "+ Thread.currentThread().getName());
        MyThread t1 = new MyThread();
        t1.start();

        MyThread1 myThread1 = new MyThread1();
        Thread t2 = new Thread(myThread1);
        t2.start();

    }
}
class MyThread extends Thread{

    @Override
    public void run() {
        for (int i = 0; i < 5; i++){
            try {
                sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("MyThread running : ("+currentThread().getName()+")");
        }
    }
}

class MyThread1 implements Runnable{
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("MyThread running : ("+Thread.currentThread().getName()+")");
        }
    }
}
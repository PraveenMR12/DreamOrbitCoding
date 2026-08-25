package com.dreamorbit.multi_thread_demo.synchronization;

public class ThreadSynchronizationDemo {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        t1.setName("Thread 1");
        MyThread t2  = new MyThread();
        t2.setName("Thread 2");

        t1.start();
        t2.start();

    }
}
class MyThread extends Thread{
    static int number=0;
    @Override
    public void run() {
        numberGame();
    }

    public static synchronized void numberGame(){
        for(int i=0; i<5; i++){
            number++;
            System.out.println(currentThread().getName()+" incrementing number to "+number);
        }
    }
}
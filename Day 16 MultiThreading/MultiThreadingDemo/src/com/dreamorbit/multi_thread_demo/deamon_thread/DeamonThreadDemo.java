package com.dreamorbit.multi_thread_demo.deamon_thread;

public class DeamonThreadDemo {
    public static void main(String[] args) {
        DaemonThread dt = new DaemonThread();
        dt.setDaemon(true);
        dt.start();
        MyThread mt = new MyThread();
        mt.start();
        System.out.println("Main thread stopped");
    }
}
class DaemonThread extends Thread{
    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            try {
                sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Daemon Thread is running");
        }

    }
}

class MyThread extends Thread{

    @Override
    public void run() {
        for (int i = 0; i < 5; i++){
            try {
                sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("MyThread running : ("+currentThread().getName()+")");
        }
    }
}
package com.dreamorbit.multi_thread_demo.synchronization;

public class ThreadSynchronizationBlock {
    final Object lockObject = new Object();

    public void newMethod() {
        synchronized (lockObject) {
            for (int i = 0; i < 5; i++) {
                System.out.println(i + ") current Thread " + Thread.currentThread().getName());
            }
        }
    }

    public static void main(String[] args) {
        ThreadSynchronizationBlock tsb = new ThreadSynchronizationBlock();
        MyThread1 t1 = new MyThread1("thread 1", tsb);
        MyThread1 t2 = new MyThread1("thread 2", tsb);
        t1.start();
        t2.start();
    }
}

class MyThread1 extends Thread {
        private final ThreadSynchronizationBlock tsb;

        public MyThread1(String name, ThreadSynchronizationBlock tsb) {
            super(name);
            this.tsb = tsb;
        }

        @Override
        public void run() {
            tsb.newMethod();
        }
}
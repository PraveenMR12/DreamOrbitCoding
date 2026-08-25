package com.dreamorbit.multi_thread_demo.join;

public class ThreadJoinDemo {
    public static void main(String[] args) {
        System.out.println("main thread starts");
        MyThread t1 = new MyThread();
        t1.setName("Thread 1");
        MyThread t2 = new MyThread();
        t2.setName("Thread 2");

        t1.start();
        try{
            t1.join();

        }catch (InterruptedException ie){
            System.out.println("Interrupted Exception");
        }

        t2.start();
        try{
            t2.join(2000);

        }catch (InterruptedException ie){
            System.out.println("Interrupted Exception");
        }



        System.out.println("main thread ends");
    }
}

class MyThread extends Thread{
    @Override
    public void run() {

        for(int i=0; i<5; i++){
            System.out.println(Thread.currentThread().getName() +" is executed "+(i+1)+ " times");
            try {
                sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}

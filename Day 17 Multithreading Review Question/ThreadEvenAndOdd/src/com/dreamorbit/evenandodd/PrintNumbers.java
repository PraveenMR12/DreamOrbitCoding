package com.dreamorbit.evenandodd;

public class PrintNumbers {
    final Object objLock = new Object();
    public void printNumbers(){
        boolean printed;
        synchronized (objLock){
            for (int i=1; i<=10; i++){
                    if (i % 2 != 0 && Thread.currentThread() instanceof OddThread) {
                        System.out.println(Thread.currentThread().getName() + " = " + i);
                        printed = true;
                    } else if (i%2==0 && Thread.currentThread() instanceof EvenThread) {
                        System.out.println(Thread.currentThread().getName()+" = "+i);
                        printed = true;
                    } else {
                        printed = false;
                        objLock.notify();
                    }

                if(printed){
                    try {
                        objLock.wait();
                    } catch (Exception e) {
//                        e.printStackTrace();
                        System.out.println("Exception");
                    }
                }
            }
        }

    }
}


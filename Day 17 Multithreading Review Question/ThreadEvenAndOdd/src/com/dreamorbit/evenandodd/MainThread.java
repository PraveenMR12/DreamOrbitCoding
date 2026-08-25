package com.dreamorbit.evenandodd;

public class MainThread {
    public static void main(String[] args) {
        PrintNumbers n = new PrintNumbers();
        EvenThread t1 = new EvenThread(n);
        OddThread t2 = new OddThread(n);

        t2.start();
        t1.start();

    }
}

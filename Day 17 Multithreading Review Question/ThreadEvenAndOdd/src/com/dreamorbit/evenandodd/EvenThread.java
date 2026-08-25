package com.dreamorbit.evenandodd;

public class EvenThread extends Thread{
    PrintNumbers n;

    public EvenThread(PrintNumbers n) {
        super("EvenThread");
        this.n = n;
    }

    @Override
    public void run() {
        n.printNumbers();

    }
}

package com.dreamorbit.evenandodd;

class OddThread extends Thread{
    PrintNumbers n;

    public OddThread(PrintNumbers n) {
        super("OddThread");
        this.n = n;
    }

    @Override
    public void run() {
        n.printNumbers();
    }
}

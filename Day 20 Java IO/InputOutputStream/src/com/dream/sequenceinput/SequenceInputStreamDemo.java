package com.dream.sequenceinput;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.SequenceInputStream;

public class SequenceInputStreamDemo {
    public static void main(String[] args) {
        try {
            FileInputStream f1 = new FileInputStream(".\\Files\\file.txt");
            FileInputStream f2 = new FileInputStream(".\\Files\\output.txt");
            SequenceInputStream seq = new SequenceInputStream(f1,f2);
            int b;
            while ((b = seq.read())!=-1){
                System.out.print((char)b);
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found");
        } catch (IOException e) {
            System.out.println("IO Exception");
        }
    }
}

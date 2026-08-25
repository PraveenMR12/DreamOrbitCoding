package com.dream.outputstream;


import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class OutputStreamDemo {
    public static void main(String[] args) {
        try {
            FileOutputStream fo = new FileOutputStream(".\\Files\\output.txt", true);
            String text = "DreamOrbit";
            byte[] b = text.getBytes();
            fo.write(b);
            fo.flush();
            fo.close();
        } catch (FileNotFoundException fe) {
            System.out.println("File not found");
        } catch (IOException e) {
            System.out.println("Exception caused by io");
        }
    }
}

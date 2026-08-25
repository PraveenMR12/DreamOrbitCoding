package com.dream.bytearrayio;

import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class ByteArrayOutputStreamDemo {
    public static void main(String[] args) {
        try {
            FileOutputStream f1 = new FileOutputStream(".\\Files\\output.txt");
            FileOutputStream f2 = new FileOutputStream(".\\Files\\file.txt");
            ByteArrayOutputStream copy = new ByteArrayOutputStream();
            String txt = "Dream Orbit123";
            byte[] b = txt.getBytes();
            copy.write(b);
            copy.writeTo(f1);
            copy.writeTo(f2);
        } catch (FileNotFoundException e) {
            System.out.println("File not found");
        } catch (IOException e) {
            System.out.println("IO Exception");
        }

    }
}

package com.dream.inputstream;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

public class  InputStreamDemo {
    public static void main(String[] args) {
        InputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream(".\\Files\\output.txt");
            int letter;
            while ((letter = fileInputStream.read()) != -1) {
                System.out.print((char) letter);
            }
            fileInputStream.close();
        } catch (FileNotFoundException fe) {
            fe.printStackTrace();
        } catch (IOException ioe) {
            System.out.println("file not found");
        }
    }
}

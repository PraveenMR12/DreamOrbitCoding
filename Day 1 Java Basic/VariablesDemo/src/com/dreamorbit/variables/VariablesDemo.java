package com.dreamorbit.variables;

import java.util.Arrays;

public class VariablesDemo {
    public static void main(String[] args) {

        System.out.println("Primitive Datatypes");
        int integerVariable = 5;
        short shortVariable = 200;
        byte byteVariable = 20;
        char characterVariable = 'p';
        boolean booleanVariable = true;
        float floatingVariable = 2.43f;
        double doubleVariable = 2.32;
        System.out.println(" int :"+integerVariable+"\n short: " +
                shortVariable+"\n byte: "+
                byteVariable+"\n char: "+
                characterVariable+"\n boolean: " +
                booleanVariable+"\n float: "+
                floatingVariable+"\n double: "+
                doubleVariable);



        System.out.println("\nNon-Primitive Datatypes");
        String stringVariable = "One String";
        int[] arrayVariable = {1,2,3,4,5,6,7,8,9};
        Object objectVariable = new Object();
        System.out.println(" String: "+stringVariable+"\n array: " +
                Arrays.toString(arrayVariable)+"\n Object: "+
                objectVariable);

        System.out.println("Integer Max "+Integer.MAX_VALUE);
        System.out.println("Integer Min "+Integer.MIN_VALUE);

        System.out.println("Long Min "+Long.MAX_VALUE);
        System.out.println("Long Min "+Long.MIN_VALUE);

        System.out.println("Short Min "+Short.MAX_VALUE);
        System.out.println("Short Min "+Short.MIN_VALUE);

        System.out.println("Byte Min "+Byte.MAX_VALUE);
        System.out.println("Byte Min "+Byte.MIN_VALUE);

        System.out.println("Character Min "+Character.MAX_VALUE);
        System.out.println("Character Min "+Character.MIN_VALUE);

        System.out.println("Float Min "+Float.MAX_VALUE);
        System.out.println("Float Min "+Float.MIN_VALUE);

        System.out.println("Double Min "+Double.MAX_VALUE);
        System.out.println("Double Min "+Double.MIN_VALUE);

    }
}

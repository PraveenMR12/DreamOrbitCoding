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

    }
}

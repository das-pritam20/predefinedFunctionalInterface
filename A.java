package com.nit.predefinedFunctionalInterface;

import java.util.Arrays;

public class A {
    public static void main(String[] args) {
        System.out.println(addition(25,49));;
    }
    /*
     * This method adds two numbers and returns the sum
     * @param a first int value
     * @param b second int value
     * @return the sum of a and b
     */
    public static int addition(int a, int b) {
//    		byte b = 127;
//    		b += 1;
//    		System.out.println(b);//-128
//    		int i = 130;
//    		byte b = (byte)i;
//    		System.out.println(b);//-126
//    		int 	i = 10;
//    		double d = 5.5;
//    		System.out.println(i + d);//15.5
//    		String a = "Hello";
//    		String b = a;
//    		b = "World";
//    		System.out.println(b);//World
    		return a+b;

    }
}


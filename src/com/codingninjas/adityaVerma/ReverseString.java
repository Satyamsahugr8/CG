package com.codingninjas.adityaVerma;

public class ReverseString {
    

    public static void main(String[] args) {
        System.out.println(reverseString("Hello"));
        // System.out.println("Hello".substring(1));
    }

    public static String reverseString(String s) {

        // base condition
        if (s.length() == 1) {
            return s;
        }

        // small problem 
        String small = reverseString(s.substring(1));

        // small + calculation
        return small + s.charAt(0);
    }
}

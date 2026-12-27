package com.codingninjas.adityaVerma;

public class Print1toN {

    public static void main(String[] args) {
        
        print(6);
    }
    
    // print 1 to n 

    public static void print(int n) {

        // base case 
        if ( n == 1 ) {
            System.out.println("1");
            return;
        }

        System.out.println(n);

        // hypothesis 
        print(n - 1);
        
        // System.out.println(n);
    }
}

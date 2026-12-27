package com.codingninjas.adityaverma;

import java.util.Stack;

public class DeleteMidElementStack {
    
    public static void main(String[] args) {
        
        Stack<Integer> stack = new Stack<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.push(5);
        stack.push(6);
        stack.push(7);

        System.out.println(stack);
        deleteMid(stack);
        System.out.println(stack);
    }

    public static void deleteMid(Stack<Integer> s) {
        // code here
        if (s == null || s.empty()) {
            return;
        }
        
        int n = s.size(); // 5 // 4
        int mid = (n+1)/2; // 3 // 3
        deleteMid(s, n, mid);
    }
    
    public static void deleteMid(Stack<Integer> s, int n, int mid) {
        int store = s.pop();
        if ( n == mid ) {
            return;
        }
        deleteMid(s, n - 1, mid);
        s.push(store);
    }
}

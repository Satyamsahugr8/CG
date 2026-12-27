package com.codingninjas.adityaVerma;

import java.util.Stack;

public class sortaStack {

    public static void main(String[] args) {
        
        Stack<Integer> stack = new Stack<>();
        // stack.add(4);
        // stack.add(16);
        // stack.add(9);
        // stack.add(8);
        // stack.add(1);
        // stack.add(3);

        sortit(stack);

        stack.stream().forEach(System.out::println);
    }
    

    public static void sortit(Stack<Integer> stack) {

        if (stack.isEmpty()) {
            return;
        }

        // base condition 
        if (stack.size() == 1) {
            return;
        }

        if (!stack.isEmpty()) {
            int i = stack.pop();

            // hypothesis /small call
            sortit(stack);

            placecorrectPosition(stack, i);
        }
    }

    public static void placecorrectPosition(Stack<Integer> stack, int i) {

        if (i < stack.peek()) {
            
            // take out first
            int topmost  = stack.pop();

            // small call
            if (!stack.isEmpty()) {
                placecorrectPosition(stack, i);
            }
            else {
                stack.add(i);
            }
            
            // put back 
            stack.add(topmost);
            return;
        }
        else {
            stack.add(i);
            return;
        }

    }
}

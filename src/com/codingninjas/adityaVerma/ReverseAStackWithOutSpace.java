package com.codingninjas.adityaVerma;

import java.util.Stack;

public class ReverseAStackWithOutSpace {
    

    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();

        stack.add(4);
        stack.add(16);
        stack.add(9);
        stack.add(8);
        stack.add(1);
        stack.add(3);

        for (Integer integer : stack) {
            System.out.println(integer);
        }

        reverseStack(stack);

        for (Integer integer : stack) {
            System.out.println(integer);
        }
    }

    public static void reverseStack(Stack<Integer> stack) {

        // if stack is empty
        if (stack.isEmpty()) {
            return;
        }

        if (stack.size() == 1) {
            return;
        }

        int top = stack.pop();
        
        // small call 
        reverseStack(stack);

        placecorrectPosition(stack, top);
    }

    private static void placecorrectPosition(Stack<Integer> stack, int top) {
        
        if (stack.isEmpty() || stack.size() == 0) {
            stack.push(top);
            return;
        }

        int temp = stack.pop();

        placecorrectPosition(stack, top);

        // place back temp to stack
        stack.push(temp);
    }
}

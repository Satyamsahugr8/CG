package com.leetcode.potd;

public class MaxDepth {

	public MaxDepth() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		//Input: s = "(1+(2*3)+((8)/4))+1"
		// Output: 3
//		String s = "(1+(2*3)+((8)/4))+1";
		String s = "()(())((()()))";
		
		System.out.println(maxDepth(s));
		
		
	}
	
	public static int maxDepth(String s) {
		
		int closedbracket = 0;
		int max = 0;
		for (int i = 0; i < s.length(); i++) {
			
//			if (Integer.parseInt(String.valueOf(s.charAt(i))) >= 0) {
//				// do nothing
//			} else if (s.charAt(i) == '+' || s.charAt(i) == '-' || s.charAt(i) == '*' || s.charAt(i) == '/') {
//				// do nothing
//			} else 
				
				if (s.charAt(i) == '(') {
				closedbracket++;
				if (closedbracket > max) {
					max = closedbracket;
				}
			} else if (s.charAt(i) == ')') {
				closedbracket--;
				
			}
			
		}
        return max;
    }

}

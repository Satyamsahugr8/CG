package com.leetcode.potd;

public class RemoveOuterParentheses {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "(()())(())";
		String s2 = "(()())(())(()(()))";
		String s3 = "()()";
		
		System.out.println(removeOuterParentheses(s));
		System.out.println(removeOuterParentheses(s2));
		System.out.println(removeOuterParentheses(s3));
		

	}
	
	public static String removeOuterParentheses(String s) {
        
		int n = s.length();
		int open = 0;
		StringBuilder sb = new StringBuilder();
		
		for (int i = 0; i < n; i++) {
			
			if (s.charAt(i) == '(') {
				open++;
				if (open > 1) {
					sb.append(s.charAt(i));
				}
			}
			else {
				open--;
				if (open > 0) {
					sb.append(s.charAt(i));
				}
			}
			
			if (open == 0) {
				// This means we have completed a primitive valid parentheses string
				// We can reset the StringBuilder for the next primitive
				// But since we are appending only when open > 1 or open > 0, we don't need to reset
			}
		}
		
		return sb.toString();
    }

}

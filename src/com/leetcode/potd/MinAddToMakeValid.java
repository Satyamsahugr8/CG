package com.leetcode.potd;

public class MinAddToMakeValid {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "())";
		String s2 = "(((()";
		String s3 = "(()()())";
		String s4 = "()))((";
		String s5 = "(()(";
		String s6 = ")(";

		System.out.println(minAddToMakeValid(s));
		System.out.println(minAddToMakeValid(s2));
		System.out.println(minAddToMakeValid(s3));
		System.out.println(minAddToMakeValid(s4));
		System.out.println(minAddToMakeValid(s5));
		System.out.println(minAddToMakeValid(s6));

	}

	public static int minAddToMakeValid(String s) {

		int open = 0;
	    int additions = 0;

	    for (int i = 0; i < s.length(); i++) {

	        if (s.charAt(i) == '(') {
	            open++;
	        } else {

	            if (open > 0) {
	                open--;
	            } else {
	                additions++;
	            }
	        }
	    }

	    return additions + open;
	}

}

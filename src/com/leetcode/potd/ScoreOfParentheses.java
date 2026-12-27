package com.leetcode.potd;

public class ScoreOfParentheses {
	
//	static int score = 0;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "()";
		String s2 = "()()";
		String s3 = "()(()())()";
		int score = 0;
		
//		System.out.println(scoreOfParentheses(s, score));
//		System.out.println(scoreOfParentheses(s2, score));
		System.out.println(scoreOfParentheses(s3));

	}
	
	public static int scoreOfParentheses(String s) {
		
		if (s == null || s.length() == 0) {
			return 0;
		}
		
		if (s.equals("()")) {
			return 1;
		}
		
		// s2 = "()()";
		//
		int n = s.length();
		int open = 0;
		int start = 0;
		int score = 0;
		
		for (int i = 0; i < n; i++) {
			
			if ( s.charAt(i) == '(' ) {
				open++;
        	}
        	
        	else {
        		open--;
        	}
			
			if ( open == 0 ) {
				String sub = s.substring(start, i+1);
				if (sub.equals("()")) {
					start = i+1;
					score += 1;
				} else {
					score += 2*scoreOfParentheses(s.substring(start+1, i));
					start = i+1;
				}
			}
		}
	
        return score;
    }

}

package com.leetcode.potd;

public class MinInsertions {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
			
		String s = "(()))";
		String s2 = "())";
		String s3 = "))())(";
		String s4 = "((((((";
		String s5 = ")))))))";
//		String s6 = "(()()(()))()((())))))";
		
		MinInsertions mi = new MinInsertions();
		System.out.println(mi.minInsertions(s));
		System.out.println(mi.minInsertions(s2));
		System.out.println(mi.minInsertions(s3));
		System.out.println(mi.minInsertions(s4));
		System.out.println(mi.minInsertions(s5));
//		System.out.println(mi.minInsertions(s6));
		
	}
	
	public int minInsertions(String s) {
        int n = s.length();
        int open = 0; // Count of unmatched '('
        int close = 0; // Count of unmatched ')'
        int insertions = 0; // Count of insertions needed
        
        for (int i = 0; i < n; i++) {
			
        	if (s.charAt(i) == '(') {
				
				if (close > 0) {
					if (close % 2 != 0) {
						insertions += Math.abs(close)/2 + 2;
					}
					else
						insertions += Math.abs(close)/2;
					
					close = 0;
				}
				
				open++;
			}
        	
			else {
				close++;				
			}
        	
        	if ( close >= 2 && open > 0 ) {
        		open = open - 1;
        		close = close - 2;
        	}
        	
		}
        
        System.out.println("open: " + open + " close: " + close);
     
        if (close > 0) {
			if (close % 2 != 0) {
				insertions += Math.abs(close)/2 + 2;
			}
			else
				insertions += Math.abs(close)/2;
		}
        
        if (open > 0) {
			if (open % 2 != 0) {
				insertions += Math.abs(open) * 2;
			}
			else
				insertions += Math.abs(open) * 2;
		}
        
        System.out.println("insertions: " + insertions);
        
        return insertions;
    }

}

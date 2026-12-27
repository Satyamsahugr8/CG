package com.leetcode.potd;

public class LongestValidParentheses {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "()(()";
		String s2 = "()(())";
		System.out.println(longestValidParentheses(s));
		System.out.println(longestValidParentheses(s2));
	}
	
	public static int longestValidParentheses(String s) {
        
        if (s.length() == 0 || s.length() == 1) {
            return 0;
        }
        
        int n = s.length();
        int i = 0;
        int max = 0;
        int open = 0;
        int countopen = 0;
        int countclose = 0;
        
        // "(()"
        //  012
        while( i < n ) {
        	
        	if ( s.charAt(i) == '(' ) {
        		countopen++;
        	}
        	
        	else {
        		countclose++;
        	}
        	
        	
        	
        	// check
        	if ( countclose > countopen ) {
        		countopen = 0;
        		countclose = 0;
        	}
        	
        	else if ( countopen == countclose ) {
    			max = Math.max(max, countclose + countopen);
    		}
        	
        	i++;
        }
        
        // backward
        int j = n - 1;
        int counto = 0;
        int countc = 0;
        while (j >= 0) {

            if (s.charAt(j) == ')') {
                countc++;
            }

            else {
                counto++;
            }

            // condition checks
            if (countc < counto) {
                counto = 0;
                countc = 0;
            }

            else if (counto == countc) {
                max = Math.max(max, countc + counto);
            }

            j--;
        }

        return max; 
    }

}

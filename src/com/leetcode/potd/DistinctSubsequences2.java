package com.leetcode.potd;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class DistinctSubsequences2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int ans = distinctSubseqII("abc");
		System.out.println("ans : " + ans);
	}
	
	public static int distinctSubseqII(String s) {
		
		if (s == null || s.isEmpty()) {
			return 0;
		}
		
		StringBuilder sb = new StringBuilder("");
		Set<String> set = new HashSet<String>();
		int n = s.length();
		int i = 0; int j = n - 1;
		int currentIndex = 0;
		recursionCall(s, 0, sb, set);
		
		// print set
		for (String string : set) {
			System.out.println("s : " + string);
		}
		
		return set.size();
    }

	private static void recursionCall(String s, int index, StringBuilder current, Set<String> set) {
		
		// reached end
	    if (index == s.length()) {
	        if (current.length() > 0) {
	            set.add(current.toString());
	        }
	        return;
	    }
		
		// 1 take
	    // 1. TAKE current character
	    current.append(s.charAt(index));
	    recursionCall(s, index + 1, current, set);

		// 2 not take
	    // BACKTRACK
	    current.deleteCharAt(current.length() - 1);

	    // 2. DON'T TAKE current character
	    recursionCall(s, index + 1, current, set);
			
	}

}

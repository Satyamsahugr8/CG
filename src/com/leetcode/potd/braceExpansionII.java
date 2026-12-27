package com.leetcode.potd;

import java.util.List;
import java.util.Stack;

public class braceExpansionII {

	public braceExpansionII() {
	}

	
	public static void main(String[] args) {
		
		braceExpansionII("{a,b},{c,{d,e}}");
	}
	
	public static List<String> braceExpansionII(String expression) {
		
		// "{a,b}{c,{d,e}}"   a,b  },{  a,{  },b
		// "{a,b},{c,{d,e}}"
		// "{{a,z},a{b,c},{ab,z}}"
		
		// talk about only union now 
		// "{a,b},{c,{d,e}}"
		// "{a,b}"  -> ["a", "b"]
		// "{a,}"
		return null;
    }
	
	public static String resolve(String s) {
		
		Stack<Character> stack = new Stack<Character>();
		int a = -1;
		int b = -1;
		
		// {a,b}
		// {a{c,b},d{f,t}g}
		
		
		System.out.println(s);
		return s;
	}
	

}

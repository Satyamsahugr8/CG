package com.adityaverma.recursion;

public class BasicRecursion {

	public static void main(String[] args) {
		
		int n = 5;
		BasicRecursion br = new BasicRecursion();
		br.printNumbers(n);
		
	}
	
	
	public void printNumbers(int n) {
		
		// base condition
		if (n == 0) {
			return;
		}
		
		// small recursion call
		printNumbers(n - 1);
		
		// calculation / print
		System.out.println(n);
	}
	
}

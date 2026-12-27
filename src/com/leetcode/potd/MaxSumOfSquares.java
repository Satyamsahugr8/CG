package com.leetcode.potd;

public class MaxSumOfSquares {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MaxSumOfSquares mss = new MaxSumOfSquares();
		int num1 = 3;
		int sum1 = 20;
		System.out.println(mss.maxSumOfSquares(num1, sum1)); // Output:
		
		int num2 = 2;
		int sum2 = 18;
		System.out.println(mss.maxSumOfSquares(num2, sum2)); // Output:
		
		int num3 = 1;
		int sum3 = 45;
		System.out.println(mss.maxSumOfSquares(num3, sum3)); // Output:

	}
	
	public String maxSumOfSquares(int num, int sum) {
		if (num * 9 < sum) {
			return "";
		}
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < num; i++) {
			int digit = Math.min(9, sum);
			sb.append(digit);
			sum -= digit;
		}
		return sb.toString();
	}

}

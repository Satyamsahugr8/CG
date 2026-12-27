package com.leetcoder.pattern.stack;

import java.util.Arrays;
import java.util.Stack;

/**
 * NextGreaterElement.java
 * 
 * Description: [Add class description here]
 * 
 * @author satyamsahu
 * @since 06-Jul-2025
 */
public class NextGreaterElement {

	public static void main(String[] args) {

		NextGreaterElement a = new NextGreaterElement();

//		int n = arr;
		int[] arr = { 2, 10, 12, 1, 11 };
		int[] ans = a.nextLargerElementRightBest(arr);
		int[] anss = a.nextLargerElementLeftBest(arr);
		
		System.out.println(Arrays.toString(ans));
		System.out.println(Arrays.toString(anss));
		
	}

	// use Stack
	public int[] nextLargerElementRightBest(int[] arr) {

		int n = arr.length;
		int[] answer = new int[n];
		Stack<Integer> stack = new Stack<>();
		Stack<Integer> stacki = new Stack<>();

		for (int i = arr.length - 1; i >= 0; i--) {
			while (!stack.isEmpty()) {
				if (arr[i] <= stack.peek()) {
					answer[i] = stacki.peek();
					stack.add(arr[i]);
					stacki.add(i);
					break;
				} else {
					stack.pop();
					stacki.pop();
				}
			}
			// check for lefted last one
			if (stack.isEmpty()) {
				answer[i] = n;
				stack.add(arr[i]);
				stacki.add(i);
			}
		}

		return answer;
	}

	public int[] nextLargerElementLeftBest(int[] arr) {

		int n = arr.length;
		int[] answer = new int[n];
		Stack<Integer> stack = new Stack<>();
		Stack<Integer> stacki = new Stack<>();

		for (int i = 0; i <= arr.length - 1; i++) {
			while (!stack.isEmpty()) {
				if (arr[i] < stack.peek()) {
					answer[i] = stacki.peek();
					stack.add(arr[i]);
					stacki.add(i);
					break;
				} else {
					stack.pop();
					stacki.pop();
				}
			}
			// check for lefted last one
			if (stack.isEmpty()) {
				answer[i] = -1;
				stack.add(arr[i]);
				stacki.add(i);
			}
		}

		return answer;
	}

	public int[] nextSmallestElementRightBest(int[] arr) {

		int n = arr.length;
		int[] answer = new int[n];
		Stack<Integer> stack = new Stack<>();
		Stack<Integer> stacki = new Stack<>();

		for (int i = arr.length - 1; i >= 0; i--) {
			while (!stack.isEmpty()) {
				if (arr[i] >= stack.peek()) {
					answer[i] = stacki.peek();
					stack.add(arr[i]);
					stacki.add(i);
					break;
				} else {
					stack.pop();
					stacki.pop();
				}
			}
			// check for left last one
			if (stack.isEmpty()) {
				answer[i] = n;
				stack.add(arr[i]);
				stacki.add(i);
			}
		}

		return answer;
	}

	public int[] nextSmallestElementLeftBest(int[] arr) {

		int n = arr.length;
		int[] answer = new int[n];
		Stack<Integer> stack = new Stack<>();
		Stack<Integer> stacki = new Stack<>();

		for (int i = 0; i <= arr.length - 1; i++) {
			while (!stack.isEmpty()) {
				if (arr[i] > stack.peek()) {
					answer[i] = stacki.peek();
					stack.add(arr[i]);
					stacki.add(i);
					break;
				} else {
					stack.pop();
					stacki.pop();
				}
			}
			// check for lefted last one
			if (stack.isEmpty()) {
				answer[i] = -1;
				stack.add(arr[i]);
				stacki.add(i);
			}
		}

		return answer;
	}

	// use 2 for loop time n^2
	public int[] nextLargerElement(int[] arr) {

		int n = arr.length; // size of array

		// To store the next greater elements
		int[] ans = new int[n];
		Arrays.fill(ans, -1);

		for (int i = 0; i < n; i++) {

			// Get the current element
			int currEle = arr[i];

			/*
			 * Nested loop to get the next greater element
			 */
			for (int j = 1; j < n; j++) {

				// Getting the hypothetical index
				// this is good
				int ind = (j + i) % n;

				// If the next greater element is found
				if (arr[ind] > currEle) {

					// Store the next greater element
					ans[i] = arr[ind];

					// Break from the loop
					break;
				}
			}
		}

		// Return the answer
		return ans;
	}

}

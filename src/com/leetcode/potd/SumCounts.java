package com.leetcode.potd;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SumCounts {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SumCounts sc = new SumCounts();
		System.out.println(sc.sumCounts(Arrays.asList(1, 1)));
		
	}
	
	public ArrayList<ArrayList<Integer>> subArrays(List<Integer> nums) {
		ArrayList<ArrayList<Integer>> result = new ArrayList<>();
		
		int i = 0;
		int n = nums.size();
		
		while (i < n) {
			int j = i;
			Set<Integer> ar = new HashSet<Integer>();
			
			while (j < n) {
				ar.add(nums.get(j));
//				System.out.println("i: " + i + ", j: " + j + ", ar: " + ar);
//				result.add(ar);
//				System.out.println(result);
				// help copilot 
				// add a new arraylist to the result
				 result.add(new ArrayList<>(ar));
				
				j++;
			}
			ar = new HashSet<Integer>();
			i++;
		}
		return result;
	}
	
	public int sumCounts(List<Integer> nums) {
		int sum = 0;
		ArrayList<ArrayList<Integer>> ans = subArrays(nums);
		for (ArrayList<Integer> subArray : ans) {
			sum += subArray.size() * subArray.size();
		}
		return sum;
    }

}

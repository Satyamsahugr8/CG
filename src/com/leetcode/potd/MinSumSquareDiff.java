package com.leetcode.potd;

public class MinSumSquareDiff {

	public static void main(String[] args) {
		
		MinSumSquareDiff mssd = new MinSumSquareDiff();
		
		int[] nums1 = {1,2,3,4};
		int[] nums2 = {2,10,20,19};
		int k1 = 0;
		int k2 = 0;
		System.out.println(mssd.minSumSquareDiff(nums1, nums2, k1, k2));
		
		int[] nums3 = {1,4,10,12};
		int[] nums4 = {5,8,6,9};
		int k3 = 1;
		int k4 = 1;
		System.out.println(mssd.minSumSquareDiff(nums3, nums4, k3, k4));

		int[] nums5 = {1,2,3,4};
		int[] nums6 = {1,2,3,4};
		int k5 = 1;
		int k6 = 1;
		System.out.println(mssd.minSumSquareDiff(nums5, nums6, k5, k6));
		
	}

	public long minSumSquareDiff(int[] nums1, int[] nums2, int k1, int k2) {
        return 0;
    }
}

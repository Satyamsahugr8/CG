package com.leetcode.potd;

import java.util.ArrayList;
import java.util.Arrays;

class TreeNode {
	int val;
	TreeNode left;
	TreeNode right;

	TreeNode() {
	}

	TreeNode(int val) {
		this.val = val;
	}

	TreeNode(int val, TreeNode left, TreeNode right) {
		this.val = val;
		this.left = left;
		this.right = right;
	}
}

public class CountNodesEqualtoAverageofSubtree {
	public int averageOfSubtree(TreeNode root) {
		ArrayList<Integer> ans = countNode(root);
		return ans.get(2);
    }

    public ArrayList<Integer> countNode(TreeNode root) {
    	
    	if ( root == null ) {
    		return new ArrayList<Integer>(Arrays.asList(0, 0, 0));
    	}
    	
    	if ( root.left  == null && root.right  == null ) {
    		ArrayList<Integer> ans = new ArrayList<Integer>();
    		ans.add(root.val); // sum
    		ans.add(1); // totalNodes
    		ans.add(1); // count
    		return ans;
    	}
    	
    	// we have left and right
    	// calculate value
    	ArrayList<Integer> left = countNode(root.left);
    	ArrayList<Integer> right = countNode(root.right);
    	
    	int sumOfCurrent = root.val + left.get(0) + right.get(0);
    	int totalCountOfNodes = 1 + left.get(1) + right.get(1);
    	int totalCount = left.get(2) + right.get(2);
    	if (root.val == sumOfCurrent / totalCountOfNodes) {
    		totalCount += 1;
    	}
    	
    	return new ArrayList<Integer>(Arrays.asList(sumOfCurrent, totalCountOfNodes, totalCount));
    }
}

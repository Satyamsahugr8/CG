package com.codingninjas.adityaverma;

public class KthGrammer {
    

    public int kthGrammar(int n, int k) {
        
        // base condition
		if (n == 1 && k == 1) {
			return 0;
		}
		
		// small recursion call
		// find the length of the row
		int length = (int) Math.pow(2, n - 1);
		int mid = length / 2;
		
		if ( k <= mid) {
			return kthGrammar(n - 1, k);
		} else {
			return 1 - kthGrammar(n - 1, k - mid);
		}

    }
}

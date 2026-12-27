package com.leetcode.potd;

import java.util.Arrays;

public class HasValidPath {
	
	static int m;
	static int n;
	static int countopen = 0;
	static int [][][] t;
	
	public static void main(String[] args) {
		
		char [][] grid = {{'(','(','('},{')','(',')'},{'(','(',')'},{'(','(',')'}};
		
		boolean s = hasValidPath(grid);
		System.out.println(s);
		
	}
	
	public static boolean hasValidPath(char[][] grid) {
		
		m = grid.length;
		n = grid[0].length;
		
		if ((m + n - 1) % 2 == 1)
          return false;
		
		if (grid[0][0] == ')' || grid[m - 1][n - 1] == '(')
          return false;
		
		return solve(grid, 0, 0);
	}
	
	private static boolean solve(char[][] grid, int x, int y) {
		
		if ( grid[x][y] == '(' ) {
			countopen += 1;
		}
		else if ( grid[x][y] == ')' ) {
			countopen -= 1;	
		}
		
		if (countopen < 0) {
			return false;
		}
		
		if (x == m - 1 && y == n - 1 && countopen == 0) {
			return true;
		}
		
		// goto right 
		if (y + 1 < n) {
			if (solve(grid, x, y + 1)) {
				return true;
			}
		}
		
		if (x + 1 < m) {
			if (solve(grid, x + 1, y)) {
				return true;
			}
		}
			
		return false;
	}
	
	
//	public static boolean hasValidPath(char[][] grid) {
//		
//		int countopen = 0;
//		m = grid.length;
//		n = grid[0].length;
//		
//		if ((m + n - 1) % 2 == 1)
//            return false;
//		
//		if (grid[0][0] == ')' || grid[m - 1][n - 1] == '(')
//            return false;
//		
//		int x = 0;
//		int y = 0;
//		
//		t = new int[m][n][201];
//        for (int[][] row : t)
//            for (int[] col : row)
//                Arrays.fill(col, -1);
//		
//        return solve(grid, 0, 0, countopen);
//    }
//
//	private static boolean solve(char[][] grid, int x, int y, int countopen) {
//		
//		countopen += (grid[x][y] == '(') ? 1 : -1;
//
//        if (countopen < 0)
//            return false;
//
//        if (t[x][y][countopen] != -1) {
//            return t[x][y][countopen] == 1;
//        }
//
//        if (x == m - 1 && y == n - 1) {
//            t[x][y][countopen] = (countopen == 0) ? 1 : 0;
//            return countopen == 0;
//        }
//		
//		if ( x == grid.length - 1 && y == grid[0].length - 1 ) {
//			return true;
//		}
//
//		// move down
//        if (x + 1 < m) {
//            if (solve(grid, x + 1, y, countopen)) {
//                t[x][y][countopen] = 1;
//                return true;
//            }
//        }
//        
//     // move right
//        if (y + 1 < n) {
//            if (solve(grid, x, y + 1, countopen)) {
//                t[x][y][countopen] = 1;
//                return true;
//            }
//        }
//        
//        t[x][y][countopen] = 0;
//        
//		return false;
//		
//	}
	
	
	
	
	
	

}

package com.adityaverma.recursion;

public class SubsetOfString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SubsetOfString obj = new SubsetOfString();
		obj.subset("ab", "");
		

	}
	
	public void subset(String str, String ans) {
		if(str.length() == 0) {
			System.out.println(ans);
			return;
		}
		
		char ch = str.charAt(0);
		String ros = str.substring(1);
		
		// take the character
		subset(ros, ans + ch);
		
		// not take the character
		subset(ros, ans);
		
	}

}

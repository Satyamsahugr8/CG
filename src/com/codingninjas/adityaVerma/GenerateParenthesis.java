package com.codingninjas.adityaVerma;

import java.util.ArrayList;
import java.util.List;

import com.adaptJavaQues.adapt1studentStringManu.Solution;

public class GenerateParenthesis {

    public static void main(String[] args) {
        GenerateParenthesis g = new GenerateParenthesis();
        System.out.println(g.generateParenthesis(2));
    }
    

    public List<String> generateParenthesis(int n) {
        //your code goes here
        List<String> answer = new ArrayList<String>();
    	createBalancedParenthesisUsingTree(n, 0, 0, "", answer);
    	// for (String integer : answer) {
		// 	System.out.println(integer);
		// }
        return answer;
    }
    
    //using tree "" choose "(" and ")"
    private static void createBalancedParenthesisUsingTree(int i, int open, int close, String str, List<String> answer) {
    	
    	if ( str.length() == 2*i && open == close ) {
    		answer.add(str);
    		return;
    	}
    	
        // left : choosing open
    	if ( open < i ) {
        	str += "(";
        	createBalancedParenthesisUsingTree(i, open+1, close, str, answer);

            // this is to remove the last char from the current string
        	str = str.substring(0, str.length() - 1);
        }
        
        // right : choosing close
        if ( close < open ) {
        	str += ")";
        	createBalancedParenthesisUsingTree(i, open, close+1, str, answer);

            // this is to remove the last char from the current string
        	str = str.substring(0, str.length() - 1);
        }
    }
}

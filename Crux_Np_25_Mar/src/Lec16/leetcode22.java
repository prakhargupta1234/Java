package Lec16;

import java.util.*;

public class leetcode22 {

	public static void main(String[] args) {
		int n = 3;
		List<String> li =new  ArrayList<>();
		Parenthesis(n, 0, 0, "",li);
		System.out.println(li);

	}

	public static void  Parenthesis(int n, int open, int close, String ans,List<String> li) {
		
		//int i =0;
		if (open == n && close == n) {
			li.add(ans);
			return;
		}
		if (open > n || close > open) {
			return ;
		}
		
		Parenthesis(n, open + 1, close, ans + "(",li);
		Parenthesis(n, open, close + 1, ans + ")",li);

		
	}

	
}

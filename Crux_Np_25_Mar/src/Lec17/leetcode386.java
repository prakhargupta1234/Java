package Lec17;

import java.util.*;

public class leetcode386 {

	public static void main(String[] args) {
		int n =100;
		List<Integer> li = new ArrayList<>();
		Lexigrophical(0,n,li);
	}
	public static void  Lexigrophical(int curr, int n,List<Integer> li) {
		
		if (curr>n) {
			return;
		}
		if (curr!=0) {
			li.add(curr);
		}
		
		int i =0;
		if (curr==0) {
			i =1;
		}
		for (; i<=9; i++) {
			Lexigrophical(curr*10+i, n,li);
		}
		
	}
	
}

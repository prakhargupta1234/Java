package Recursion_Assignment;

import java.util.Scanner;

import Lec5.replace0to5;

public class Replace_all_0_s_with_5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		System.out.println(Replace_all_0_s_with_5(n));
	}

	private static int Replace_all_0_s_with_5(int n) {
		String s= ""+n;
		String ans="";
		for (int i = 0; i < s.length(); i++) {
			if (s.charAt(i)=='0') {
				ans= ans+"5";
			}else {
				ans= ans+s.charAt(i);
			}
			
		}
		
		return Integer.parseInt(ans);
	}

}

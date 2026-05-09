package Recursion_Assignment;

import java.util.Scanner;

public class Replace_all_ {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			String s= sc.next();
			System.out.println(Replace_all_π(s));
		}
	}

	private static String Replace_all_π(String s) {
		String ans="";
		
		for (int i = 0; i < s.length(); i++) {
			if (i + 1 < s.length() && s.charAt(i)=='p'&& s.charAt(i+1)=='i') {
				ans= ans+3.14;
				i++;
			}else {
				ans= ans+s.charAt(i);
			}
		}
		
		//if (s.charAt(s.length()-1)!='i') {
		//	ans= ans+s.charAt(s.length()-1);
		//}
		
		return ans;
	}

}

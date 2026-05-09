package Recursion_Assignment;

import java.util.Scanner;

import Lec15.recur_sum_of_digit;

public class Count_Remove_and_Replace_hi {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		String s= sc.next();
		System.out.println(Count(s));
		System.out.println(Remove(s));
		System.out.println(Replace_hi(s));
	}

	private static String Replace_hi(String s) {
		String ans="";
		for (int i = 0; i < s.length()-1; i++) {
			char c1= s.charAt(i);
			char c2= s.charAt(i+1);
			if (c1=='h'&&c2=='i') {
				ans= ans+"bye";
				i++;
			}else {
				ans= ans+c1;
			}
		}
		
	//	if (s.charAt(s.length()-1)!= 'i') {
			ans= ans+s.charAt(s.length()-1);
	//	}
	
		return ans;
	}

	private static String Remove(String s) {
		String ans="";
		for (int i = 0; i < s.length()-1; i++) {
			char c1= s.charAt(i);
			char c2= s.charAt(i+1);
			if (c1=='h'&&c2=='i') {
				
				i++;
			}else {
				ans= ans+c1;
			}
		}
		ans= ans+s.charAt(s.length()-1);
		return ans;
	}

	private static int Count(String s) {
		int c=0;
		for (int i = 0; i < s.length()-1; i++) {
			char c1= s.charAt(i);
			char c2= s.charAt(i+1);
			if (c1=='h'&&c2=='i') {
				c++;
			}
		}
		
		return c;
	}

}

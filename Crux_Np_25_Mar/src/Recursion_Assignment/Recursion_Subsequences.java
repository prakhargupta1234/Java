package Recursion_Assignment;

import java.util.Scanner;

public class Recursion_Subsequences {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String s = sc.next();
		Print(s, "");
		System.out.println();
		System.out.println(c);
	}
	static int c=0;
	public static void Print(String ques, String ans) {
		if (ques.length()==0) {
			c++;
			System.out.print(" "+ans);
			
			return;
		}
		
		char ch = ques.charAt(0);
		Print(ques.substring(1), ans);
		Print(ques.substring(1), ans+ch);
	}

}

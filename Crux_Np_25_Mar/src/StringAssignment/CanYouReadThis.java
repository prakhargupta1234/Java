package StringAssignment;

import java.util.Scanner;

public class CanYouReadThis {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		String  s= sc.next();
		CanYouRead(s);
		
		
	}

	public  static void CanYouRead(String s) {
		String ans= String.valueOf(s.charAt(0));
		for (int i = 1; i < s.length(); i++) {
			int n= s.charAt(i)-'A';
			if (n>=0&& n<25) {
				System.out.println(ans);
				ans="";
			}
			ans= ans+s.charAt(i);
		}
		System.out.println(ans);
	}

}

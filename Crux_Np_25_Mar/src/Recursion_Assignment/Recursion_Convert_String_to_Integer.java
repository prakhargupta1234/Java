package Recursion_Assignment;

import java.util.Scanner;

public class Recursion_Convert_String_to_Integer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		String s= sc.next();
		System.out.println(Recursion_Convert_String_to_Integer(s));
	}

	public  static long  Recursion_Convert_String_to_Integer(String s) {
		long ans=0;
		int n = s.length();
		for (int i = 0; i < n; i++) {
			long num= (long) ((s.charAt(i)-'0')*Math.pow(10, n-i-1));
			ans= ans+num;
		}
		return ans;
		
	}

}

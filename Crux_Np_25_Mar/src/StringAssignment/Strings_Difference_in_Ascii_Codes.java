package StringAssignment;

import java.util.Scanner;

public class Strings_Difference_in_Ascii_Codes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String s= sc.next();
		System.out.println(Strings_Difference(s));
	}

	public static String Strings_Difference(String s) {
		String ans=String.valueOf(s.charAt(0));
		
		for (int i = 1; i < s.length(); i++) {
			char ch1= s.charAt(i-1);
			char ch2= s.charAt(i);
			int diff= ch2-ch1;
			ans= ans+diff+ch2;
		}
		return ans;
	}
}

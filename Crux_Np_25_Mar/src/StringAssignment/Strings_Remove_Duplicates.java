package StringAssignment;

import java.util.Scanner;

public class Strings_Remove_Duplicates {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		String s= sc.next();
		System.out.println(Remove_Duplicate(s));
	}

	public static String Remove_Duplicate(String s) {
		int j=0;
		String ans=String.valueOf(s.charAt(0));
		for (int i = 0; i < s.length()-1; i++) {
			if (s.charAt(i)!= s.charAt(i+1)) {
				ans= ans+s.charAt(i+1);
			}
		}
		return ans;
	}

}

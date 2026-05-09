package StringAssignment;

import java.util.Scanner;

public class Strings_isPalindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String s = sc.next();
		System.out.println(CheckPalindrome(s));
	}

	public static boolean CheckPalindrome(String s) {
		int i=0;
		int j= s.length()-1;
		while (i<j) {
			if (s.charAt(i)!= s.charAt(j)) {
				return false;
			}
			i++;
			j--;
		}
		return true;
	}

}

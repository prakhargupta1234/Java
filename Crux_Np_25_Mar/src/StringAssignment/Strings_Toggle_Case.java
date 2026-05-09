package StringAssignment;

import java.util.Scanner;

public class Strings_Toggle_Case {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String s= sc.next();
		System.out.println(Strings_Toggle_Case(s));
	}

	public static String Strings_Toggle_Case(String s) {
		
		String ans="";
		for (int i = 0; i < s.length(); i++) {
			char ch= s.charAt(i);
			if (Character.isLowerCase(ch)) {
				ch= Character.toUpperCase(ch);
				ans= ans+ch;
			}else {
				ch= Character.toLowerCase(ch);
				ans= ans+ch;
			}
		}
		return ans;
	}

}

package Solve;

import java.util.Scanner;

public class Short_Substrings {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			String s= sc.next();
			String ans= "";
			for (int j = 0; j < s.length(); j+=2) {
				ans= ans+s.charAt(j);
			}
			if(s.length()>1) {
				ans= ans+ s.charAt(s.length()-1);
			}
			
			System.out.println(ans);
		}
	}

}

package Solve;

import java.util.Scanner;

public class Codeforces_Checking {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		String s= "codeforces";
		int t= sc.nextInt();
		for (int i = 0; i < t; i++) {
			String ch= sc.next();
			if(s.contains(ch)) {
				System.out.println("YES");
			}else {
				System.out.println("NO");
			}
		}

	}

}

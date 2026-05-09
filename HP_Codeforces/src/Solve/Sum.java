package Solve;

import java.util.Scanner;

public class Sum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int a= sc.nextInt();
			int b= sc.nextInt();
			int c= sc.nextInt();
			if(Sum(a,b,c)) {
				System.out.println("YES");
			}else {
				System.out.println("NO");
			}
		}
	}

	private static boolean Sum(int a, int b, int c) {
		if((a+b)==c||(b+c)==a|| a+c==b) {
			return true;
		}
		return false;
	}

}

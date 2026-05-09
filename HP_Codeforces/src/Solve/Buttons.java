package Solve;

import java.util.Scanner;

public class Buttons {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i <t; i++) {
			int a= sc.nextInt();
			int b= sc.nextInt();
			int c= sc.nextInt();
			System.out.println(Buttons(a,b,c));
			
		}

	}

	private static String Buttons(int a, int b, int c) {
		
		int an= Math.ceilDiv(c, 2);
		int ka= Math.floorDiv(c, 2);
		if(an+a>ka+b ) {
			return "First";
		}else {
			return "Second";
		}
	}

}

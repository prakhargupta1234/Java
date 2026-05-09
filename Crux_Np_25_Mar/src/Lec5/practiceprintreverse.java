package Lec5;

import java.util.Scanner;

public class practiceprintreverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		123456789
//		987654321
		
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int rev =0;
		
		while(n>0) {
			int rem = n %10;
			rev = rev *10+rem;
			n = n/10;
		}
		System.out.println(rev);

	}

}

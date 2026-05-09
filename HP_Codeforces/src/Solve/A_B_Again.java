package Solve;

import java.util.Scanner;

public class A_B_Again {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			int sum =0;
			while(n>0) {
				int rem= n%10;
				sum+= rem;
				n= n/10;
			}
			System.out.println(sum);
		}

	}

}

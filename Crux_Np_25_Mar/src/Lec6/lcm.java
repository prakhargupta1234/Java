package Lec6;

import java.util.Scanner;

public class lcm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		int divident = sc.nextInt();
		int divisor= sc.nextInt();
		int i =divident;
		int j = divisor;
		while(divident%divisor!=0) {
			int rem = divident%divisor;
			divident = divisor;
			divisor=rem;
		}
		
		int lcm =i *j/divisor;
		System.out.println(lcm);


	}

}

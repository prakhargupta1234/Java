package Lec5;

import java.util.Scanner;

public class replace0to5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		long n =sc.nextLong();
		int num =0;
		while(n>0) {
			int rem =(int)n%10;
			if(rem == 0) {
				rem =5;
				}
				num = num *10+rem;
				n =n/10;
			}
			
			int nu=0;
			while(num>0) {
				int r =num%10;
				nu = nu*10+r;
				num = num/10;
			}
			
			System.out.println(nu);
		}
	}



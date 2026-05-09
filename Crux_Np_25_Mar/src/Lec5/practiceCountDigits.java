package Lec5;

import java.util.Scanner;

public class practiceCountDigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int c = sc.nextInt();
		int count=0;
		
		while(n>0) {
			
			int rem =n%10;
			if(rem == c) {
				count++;
			}
			n =n/10;	
			
		}
		System.out.println(count);

	}

}

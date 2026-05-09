package Lec6;

import java.util.Scanner;

public class inverse_a_num {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		System.out.println(inverse(n));
		

	}
	public static  int  inverse(int n) {
		int sum =0;
		int pos=1;
		
		while(n>0) {
			int rem = n %10;
			sum = sum + (int)(pos*Math.pow(10, rem-1));
			n = n/10;
			pos++;
		}
		return sum;
		
	}
	
	

}

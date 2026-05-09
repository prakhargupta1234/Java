package Recursion_Assignment;

import java.util.Scanner;

import Lec5.replace0to5;

public class Odd_Even_Using_Recursion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int n = sc.nextInt();
		odd(n);
		even(n, 2);
	}

	public static  void  odd(int n) {
		if (n<1) {
			return;
		}
		
		if (n%2!=0) {
			System.out.println(n);
		}
		
		odd(n-1);
	} 
	
	public static  void  even(int n, int i) {
		if (i>n) {
			return;
		}
		
		System.out.println(i);
		
		even(n, i+2);
	} 
}

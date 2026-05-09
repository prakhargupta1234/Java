package Recursion_Assignment;

import java.util.Scanner;

public class Nth_Triangle_Recursion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		Nth_Triangle_Recursion(n,0);
	}

	private static void Nth_Triangle_Recursion(int n, int i) {
		if (n<0) {
			System.out.println(i);
			return;
		}
		
		Nth_Triangle_Recursion(n-1, i+n);
		
	}

}

package Recursion_Assignment;

import java.util.Scanner;

public class First_Index {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr= new int[n];
		
		for (int i = 0; i < arr.length; i++) {
			arr[i]= sc.nextInt();
		}
		int m = sc.nextInt();
		System.out.println(First_Index(n, arr, m,0));
	}

	private static int  First_Index(int n, int[] arr, int m, int i) {
		if (i==n) {
			return -2;
		}
		if (arr[i]==m) {
			return  i;
		}
		return First_Index(n, arr, m, i+1);
	}
}

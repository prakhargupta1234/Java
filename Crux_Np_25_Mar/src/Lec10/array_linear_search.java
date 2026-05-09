package Lec10;

import java.util.Scanner;

public class array_linear_search {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr= new int[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i]= sc.nextInt();
		}
		int t= sc.nextInt();
		System.out.println(linear_search(arr, t));
		
	}
	public static int linear_search(int[] arr, int t) {
		for (int i = 0; i < arr.length; i++) {
			if(arr[i]==t) {
				return i;
			}
		}
		return -1;
	}
}




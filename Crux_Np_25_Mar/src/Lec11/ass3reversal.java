package Lec11;

import java.util.Scanner;

public class ass3reversal {

	public static void main(String[] args) {
		
	//	int[] arr = { 1, 2, 3, 4, 5, 6, 7 };
		Scanner sc = new Scanner(System.in);
		int k = sc.nextInt();
		int[] arr1 = new int[k];
		for (int i = 0; i < arr1.length; i++) {
			arr1[i]= sc.nextInt();
		}
		Reverse(arr1, k);
		for (int i = 0; i < arr1.length; i++) {
			System.out.print(arr1[i]);
		}
	}
	
	public static void Reverse(int[] arr1 , int k) {
		int n = arr1.length;
		//k = k % n;	
		for (int i = 0; i < arr1.length+1; i++) {
			reverse(arr1, 0,n-k-1);
			reverse(arr1, n-k,n-1);
			reverse(arr1, 0,n-1);
		}
	
		
		
	}
	
	public static void reverse(int[]arr1 ,int i, int j ) {
		
		while(i<j) {
			int temp= arr1[i];
			arr1[i] = arr1[j];
			arr1[j]=temp;
			i++;
			j--;			
		}
	}

}

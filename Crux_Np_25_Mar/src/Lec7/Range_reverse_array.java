package Lec7;

import java.util.Scanner;

public class Range_reverse_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub


		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr= new int[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i]= sc.nextInt();
		}
		reverse(arr, 2,6);
		
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i]+" ");
		}

	}
	
	public static void reverse(int[]arr ,int i, int j ) {
	
		while(i<j) {
			int temp= arr[i];
			arr[i] = arr[j];
			arr[j]=temp;
			i++;
			j--;
			
		}
	}



}
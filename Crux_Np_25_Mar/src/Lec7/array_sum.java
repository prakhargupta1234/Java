package Lec7;

import java.util.Scanner;

public class array_sum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr= new int[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i]= sc.nextInt();
		}
		add(arr);
		
		
	}
	
	public static void add(int[]arr ) {
	
		int i =0;
		int sum =0;
		while(i<arr.length) {
			sum = sum +arr[i];
			i++;
		}
		System.out.println(sum);
	}



}
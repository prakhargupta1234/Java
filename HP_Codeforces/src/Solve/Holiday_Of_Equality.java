package Solve;

import java.util.Scanner;

public class Holiday_Of_Equality {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int n= sc.nextInt();
		int[] arr= new int[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i]= sc.nextInt();
		}
		
		int max= arr[0];
		int sum =arr[0];
		for (int i = 1; i < arr.length; i++) {
			max= Math.max(max, arr[i]);
			sum+= arr[i];
		}
		
		int ans= (max*n)-sum;
		System.out.println(ans);
		
		

	}

}

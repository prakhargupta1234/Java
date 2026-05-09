package Contest;

import java.util.Scanner;

public class MaximumScore {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n= sc.nextInt();
			int arr1[]= new int [n];
			int arr2[]= new int[n];
			for (int j = 0; j < arr2.length; j++) {
				arr1[j]= sc.nextInt();
			}
			for (int j = 0; j < arr2.length; j++) {
				arr2[j]= sc.nextInt();
			}
			System.out.println(MaximumScore(n, arr1,arr2));
			
		}
	}

	private static int  MaximumScore(int n, int[] arr1, int[] arr2) {
		int min= Integer.MAX_VALUE;
		int total= 0;
		for(int i=0; i<n;i++) {
			total = total+arr1[i];
			int diff= arr1[i]- arr2[i];
			min= Math.min(min, diff);
		}
		return total - min;
	}
}

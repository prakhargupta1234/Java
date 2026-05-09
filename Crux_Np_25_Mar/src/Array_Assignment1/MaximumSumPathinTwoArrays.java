package Array_Assignment1;

import java.util.Scanner;

public class MaximumSumPathinTwoArrays {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i <t; i++) {
			int n = sc.nextInt();
			int m = sc.nextInt();
			int [] arr1= new int [n];
			int [] arr2= new int[m];
			for (int j = 0; j < arr1.length; j++) {
				arr1[j]= sc.nextInt();
			}
			
			for (int j = 0; j < arr2.length; j++) {
				arr2[j]= sc.nextInt();
			}
			
		System.out.println(Sum(arr1, arr2));
		}
	}
	public static int  Sum(int[] arr1, int [] arr2) {
		int i=0;
		int j =0;
		int sum1=0;
		int sum2=0;
		int max=0;
		int n = arr1.length;
		int m = arr2.length;
		
		while (i<n &&j<m) {
			if (arr1[i]<arr2[j]) {
				sum1+=arr1[i];
				i++;
			}
			
			else if (arr2[j]<arr1[i]) {
				sum2+= arr2[j];
				j++;
				
			}else {
				max= max+ Math.max(sum1, sum2)+arr1[i];
				sum1=0;
				sum2=0;
				i++;
				j++;
			}
		}
		while (i<n) {
			sum1+=arr1[i];
			i++;
		}
		
		while (j<m) {
			sum2+=arr2[j];
			j++;
			}
		
		max= max+Math.max(sum2, sum1);
		return max;
		
	}

}

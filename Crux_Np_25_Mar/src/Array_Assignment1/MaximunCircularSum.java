package Array_Assignment1;

import java.util.Scanner;

public class MaximunCircularSum {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			int[] arr = new int[n];
			for (int j = 0; j < arr.length; j++) {
				arr[j] = sc.nextInt();
			}
			System.out.println(CircularSum(arr));

		}

	}

	public static int CircularSum(int[] arr) {
		int totalsum = 0;
		for (int i = 0; i < arr.length; i++) {   //total arraysum
			totalsum = totalsum + arr[i];
		}

		int sum3 = 0;
		int contri = Integer.MIN_VALUE;   //normal kadanes algorithm
		for (int i = 0; i < arr.length; i++) {  // contributes 
			sum3 = sum3 + arr[i]; 
			contri = Math.max(contri, sum3);  //handle  array [-8,-9,9,10,-11,-12]
			if (sum3 < 0) {						//return sum of 9,10-->19
				sum3 = 0;
			}

		}
		if (contri<0) {					//if array contains all negative number 
			return contri;
		}
		for (int i = 0; i < arr.length; i++) {      // inverse the array means +ve value to -ve value
			arr[i] = arr[i] * -1;
		}

		int sum2 = 0;
		int noncontri = Integer.MIN_VALUE;          //inverse kdanes algo
		for (int i = 0; i < arr.length; i++) {     //find non contributers 
			sum2 = sum2 + arr[i];
			noncontri = Math.max(noncontri, sum2);
			if (sum2 < 0) {
				sum2 = 0;
			}
		}

		noncontri= totalsum + noncontri;     // handle circular array [-8,8,-9,9,10,-11,12]
		return Math.max(contri, noncontri);   //return max value
	}

}

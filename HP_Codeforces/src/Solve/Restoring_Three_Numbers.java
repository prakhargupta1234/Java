package Solve;

import java.util.Arrays;
import java.util.Scanner;

public class Restoring_Three_Numbers {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int n = 4;
		int [] arr= new int[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i]= sc.nextInt();
		}
		Arrays.sort(arr);
		int x= arr[3];
		int a= x-arr[0];
		int b = x- arr[1];
		int c= x-arr[2];
		System.out.println(a+" "+b+" "+c);
	}

}

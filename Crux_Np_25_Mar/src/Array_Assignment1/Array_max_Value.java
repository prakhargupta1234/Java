package Array_Assignment1;

import java.util.Scanner;

public class Array_max_Value {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i]= sc.nextInt();
		}
		System.out.println(Max_value(arr));

	}

	public static int  Max_value(int[] arr) {
		int max= Integer.MIN_VALUE;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i]> max) {
				max = arr[i];
			}
		}
		return max;
		
	}

}

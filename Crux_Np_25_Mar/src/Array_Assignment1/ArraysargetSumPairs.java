package Array_Assignment1;

import java.lang.annotation.Target;
import java.util.Scanner;

public class ArraysargetSumPairs {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();

		}
		int target = sc.nextInt();
		targetSum(arr, target);
	}

	public static void targetSum(int[] arr, int target) {

		for (int i = 0; i < arr.length - 1; i++) {
			// for (int j = i; j < arr.length; j++) {
			int j = i + 1;
			while (j < arr.length) {
				int sum = arr[i] + arr[j];
				if (sum == target) {
					int max = Math.max(arr[i], arr[j]);
					int min = Math.min(arr[i], arr[j]);
					System.out.println(min + " and " + max);
				}
				j++;
			}

		}
	}
}

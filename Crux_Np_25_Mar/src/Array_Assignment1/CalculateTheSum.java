package Array_Assignment1;

import java.util.Scanner;

public class CalculateTheSum {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		int o = sc.nextInt();
		int[] operation = new int[o];
		for (int i = 0; i < o; i++) {
			operation[i] = sc.nextInt();
		}

		System.out.println(CalculateTheSum(arr, o, operation));
	}

	public static int CalculateTheSum(int[] arr, int o, int[] operation) {
		
		int sum = 0;
		for (int j = 0; j < o; j++) {
			sum=0;
			int[] temp = new int[arr.length];
			
			for (int i = 0; i < arr.length; i++) {
				temp[i] = arr[i] + arr[((i - operation[j] )+ arr.length) % arr.length];
				//System.out.println(temp[i]);
			}

		
			//System.out.println(sum);
			//max = Math.max(sum, max);
			arr = temp;

		}
		for (int i = 0; i < arr.length; i++) {
			sum = sum + arr[i];
		}
		int ans= sum % ((int)Math.pow(10, 9)+7);
		return ans;

	}
}

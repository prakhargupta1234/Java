package Hashing;

import java.util.Scanner;

public class Array_Hashing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr = { 1, 2, 1, 3, 4, 7 };
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		int[] freq = new int[10];
		for (int i = 0; i < arr.length; i++) {
			int idx = arr[i];
			freq[idx]++;
		}

		
		for (int i = 0; i < n; i++) {
			int f = sc.nextInt();
			System.out.println(freq[f]);
		}
	}

}

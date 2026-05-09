package Solve;

import java.util.Scanner;

public class Arrival_of_the_General {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int n = sc.nextInt();
		int[] a = new int[n];

		for (int i = 0; i < n; i++) {
			a[i] = sc.nextInt();
		}

		int maxPos = 0;
		int minPos = 0;

		for (int i = 0; i < n; i++) {
			if (a[i] > a[maxPos]) {
				maxPos = i;
			}
			if (a[i] <= a[minPos]) {
				minPos = i; 
			}
		}

		int swaps = maxPos + (n - 1 - minPos);

		if (maxPos > minPos) {
			swaps--; 
		}

		System.out.println(swaps);
	}
}

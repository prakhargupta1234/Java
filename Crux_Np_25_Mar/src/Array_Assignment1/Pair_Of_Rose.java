package Array_Assignment1;

import java.util.Arrays;
import java.util.Scanner;

public class Pair_Of_Rose {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			int[] arr = new int[n];
			for (int j = 0; j < arr.length; j++) {
				arr[j] = sc.nextInt();
			}
			int max_budget = sc.nextInt();
			Max_Pair(arr, max_budget);
		}

	}

	public static void Max_Pair(int[] arr, int max_budage) {
		//int[] val = new int[2];
		//int diff = max_budage;
	
		int[] f = new int[2];
//		for (int i = 0; i < arr.length - 1; i++) {
//			for (int j = i + 1; j < arr.length; j++) {
//				if (arr[i] + arr[j] == max_budage) {
//
//					int ans = Math.abs(arr[i] - arr[j]);
//					if (ans < diff) {
//						diff = ans;
//						f[0] = Math.min(arr[i], arr[j]);
//						f[1] = Math.max(arr[i], arr[j]);
//					}
//				}
//				
//
//			}
//
//		}
		Arrays.sort(arr);
		int j=arr.length-1;
		int i=0;
		int diff= Integer.MAX_VALUE;
		int p=0;
		int q=0;
		while (i<j) {
			if (arr[i]+arr[j]==max_budage&&diff>arr[j]-arr[i]) {
				diff=arr[j]-arr[i];
				
				p=i;
				q=j;
				i++;
				j--;
			}else if (arr[i]+arr[j]>max_budage) {
				j--;
			}else {
				i++;
			}
		}
		

		System.out.println("Deepak should buy roses whose prices are " + arr[p] + " and " + arr[q] + ".");

	}

}

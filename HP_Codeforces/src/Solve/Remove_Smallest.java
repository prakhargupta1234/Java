package Solve;

import java.util.Arrays;
import java.util.Scanner;

public class Remove_Smallest {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int  t= sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n =sc.nextInt();
			int[] arr= new int[n];
			for (int j = 0; j < arr.length; j++) {
				arr[j]=sc.nextInt();
			}
			
			if(Remove_Smallest(n, arr)) {
				System.out.println("YES");
			}else {
				System.out.println("NO");
			}
		}

	}

	private static boolean Remove_Smallest(int n, int[] arr) {
		if(arr.length<=1) {
			return true;
		}
		Arrays.sort(arr);
		for (int i = 1; i < arr.length; i++) {
			if(arr[i]- arr[i-1]>1) {
				return false;
			}
		}
		return true;
	}

}

package Solve;

import java.util.Arrays;
import java.util.Scanner;

public class Increasing {

	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n =sc.nextInt();
			int[] arr= new int[n];
			for (int j = 0; j < arr.length; j++) {
				arr[j]= sc.nextInt();
			}
			if(Increasing(n, arr)) {
				System.out.println("YES");
			}else {
				System.out.println("NO");
			}
		}

	}

	private static boolean Increasing(int n, int[] arr) {
		Arrays.sort(arr);
		for(int i=0;i<n-1;i++) {
			if (arr[i]== arr[i+1]) {
				return false;
			}
		}
		return true;
	}

}

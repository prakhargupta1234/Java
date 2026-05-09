package Recursion_Assignment;

import java.util.Scanner;

public class Last_Index {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr= new int[n];
		
		for (int i = 0; i < arr.length; i++) {
			arr[i]= sc.nextInt();
		}
		int m = sc.nextInt();
		System.out.println(Last_IndexR(n, arr, m,-1,0));
	}

	private static int  Last_IndexR(int n, int[] arr, int m,int ans, int i) {
		if (i==n) {
			return ans;
		}
		if (arr[i]==m) {
			ans= i;
		}
		return Last_IndexR(n, arr, m, ans, i+1);
	}

	private static int  Last_Index(int n, int[] arr, int m) {
		int ans=-1;
		for (int i = 0; i < arr.length; i++) {
			if ( arr[i]==m) {
				ans= i;
			}
		}
		
		return ans;
	}
	
}

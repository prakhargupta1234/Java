package Solve;

import java.util.Scanner;

public class Blank_Space {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n=sc.nextInt();
			int [] arr= new int [n];
			for (int j = 0; j < arr.length; j++) {
				arr[j]= sc.nextInt();
			}
			
			
			System.out.println(Blank_Space(n, arr));
		}
	}

	private static int Blank_Space(int n, int[] arr) {
		int ans=0;
		int curr=0;
		for (int i = 0; i < arr.length; i++) {
			if(arr[i]==0) {
				curr++;
			}else {
				ans= Math.max(ans, curr);
				curr=0;
			}
		}
		ans= Math.max(ans, curr);
		return ans;
	}
}

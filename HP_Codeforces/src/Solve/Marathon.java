package Solve;

import java.util.Scanner;

public class Marathon {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i <t; i++) {
			int arr[] = new int[4];
			for (int j = 0; j < arr.length; j++) {
				arr[j]= sc.nextInt();
			}
			int ans=0;
			for (int j = 1; j < arr.length; j++) {
				if(arr[0]<arr[j]) {
					ans++;
				}
			}
			System.out.println(ans);
		}

	}

}

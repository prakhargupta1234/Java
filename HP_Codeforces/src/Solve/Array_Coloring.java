package Solve;

import java.util.Scanner;

public class Array_Coloring {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i <t; i++) {
			int n = sc.nextInt();
			int[] arr= new int[n];
			for (int j = 0; j < arr.length; j++) {
				arr[j]= sc.nextInt();
			}
			
			
			int sum=0;
			boolean odd=false;
			for (int j = 0; j < arr.length; j++) {
				sum+= arr[j];
				if(arr[j]%2!=0) {
					odd= true;
				}
			}
			
			if((sum%2)==0) {
				System.out.println("YES");
			}else {
				System.out.println("NO");
			}
		}

	}

}

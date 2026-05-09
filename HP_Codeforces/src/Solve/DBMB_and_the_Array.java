package Solve;

import java.util.Scanner;

public class DBMB_and_the_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc= new Scanner(System.in);
		int  t= sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			int s= sc.nextInt();
			int x= sc.nextInt();
			int[] arr= new int [n];
			int sum=0;
			for (int j = 0; j < arr.length; j++) {
				arr[j]= sc.nextInt();
				sum= sum+ arr[j];
			}
			int diff= s-sum;
			if(diff>=0&&diff%x==0) {
				System.out.println("Yes");
			}else {
				System.out.println("No");
			}
		}
	}

}

package Solve;

import java.util.Scanner;

public class Games {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int n = sc.nextInt();
		int[][] arr =new int [n][2];
		for (int i = 0; i < arr.length; i++) {
			arr[i][0]= sc.nextInt();
			arr[i][1]= sc.nextInt();
		}
		
		int c=0;
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length; j++) {
				if( i!=j&&arr[i][0]== arr[j][1]) {
					c++;
				}
			}
		}
		System.out.println(c);
	}

}

package Solve;

import java.util.Scanner;

public class Line_Trip {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int  t= sc.nextInt();
		for (int i = 0; i <t; i++) {
			int n = sc.nextInt();
			int x= sc.nextInt();
			int [] arr= new int[n];
			for (int j = 0; j < arr.length; j++) {
				arr[j]= sc.nextInt();
			}
			
			System.out.println(Line_Trip(n , x, arr));
		}

	}

	private static int  Line_Trip(int n, int x, int[] arr) {
		
		int max= 0;
		max= arr[0]-0;
		for(int i=1;i<n;i++) {
			max= Math.max(max, arr[i]- arr[i-1]);
			
		}
		
		max= Math.max(max, 2*(x-(arr[n-1])));
		return max;
	}

}

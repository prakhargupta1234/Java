package TwoDArrayAssignment;

import java.util.Scanner;

public class ColumnwithmaximumsuminaMatrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[][] arr = new int[n][n];
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length; j++) {
				arr[i][j] = sc.nextInt();
			}
		}
		
		int [] r= Columnwithmaximumsum(arr);
		for (int i = 0; i < r.length; i++) {
			System.out.print(r[i]+" ");
		}
	}

	public static int[] Columnwithmaximumsum(int[][] arr) {
		int idx = -1;
		
		int ans = 0;
		for (int i = 0; i < arr.length; i++) {
			int sum = 0;
			for (int j = 0; j < arr.length; j++) {
				sum = sum + arr[j][i];
			}
			if (ans<sum) {
				ans= sum;
				idx= i+1;
				
			}
		}
		return new int[] {idx,ans};
	}
}

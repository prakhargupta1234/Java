package TwoDArrayAssignment;

import java.util.Scanner;

public class ABooleanMatrix {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int m = sc.nextInt();
		int n= sc.nextInt();
		int[][] arr= new int [m][n];
		
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[0].length; j++) {
				arr[i][j]= sc.nextInt();
			}
		}
		CetZeroes(arr);
	}

	public static void CetZeroes(int[][] arr) {
		int[][] ans = new int[arr.length][arr[0].length];
        for (int i = 0; i < arr.length; i++) {
            ans[i] = arr[i].clone();
        }
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[0].length; j++) {
				if (arr[i][j] == 1) {
					Zeros(ans, i, j);
				}
			}
		}

		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[0].length; j++) {
				System.out.print(ans[i][j] + " ");
			}
			System.out.println();
		}
	}

	public static void Zeros(int[][] arr, int i, int j) {
		for (int k = 0; k < arr[0].length; k++) {
			arr[i][k]=1;
		}
		
		for (int k = 0; k < arr.length; k++) {
			arr[k][j]=1;
		}
	}

}

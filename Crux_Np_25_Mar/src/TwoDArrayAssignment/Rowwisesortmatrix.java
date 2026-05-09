package TwoDArrayAssignment;

import java.util.Scanner;

public class Rowwisesortmatrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int n = sc.nextInt();
		int m= sc.nextInt();
		int[][] arr= new int[n][m];
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[0].length; j++) {
				arr[i][j]=sc.nextInt();
			}
		}
		Sort(arr);
		
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[0].length; j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
	}
	public static void Sort(int[][] arr) {
		for (int i = 0; i < arr.length; i++) {
			int [] s= new int[arr[0].length];
			for (int j = 0; j < arr[0].length; j++) {
				s[j]= arr[i][j];
			}
			Sorting(arr,s,i);
		}
	}
	public static void Sorting(int[][] arr, int[] s, int k) {
		
		

			for (int turn = 1; turn < s.length; turn++) {
				for (int i = 0; i < s.length - turn; i++) {
					if (s[i] >= s[i + 1]) {
						int temp = s[i];
						s[i] = s[i + 1];
						s[i + 1] = temp;
					}
				}
			}
			
			for (int i = 0; i < arr[0].length; i++) {
				arr[k][i]=s[i];
			}
		
	}

}

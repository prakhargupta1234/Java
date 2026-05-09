package Array_Assignment1;

import java.util.Arrays;
import java.util.Scanner;

public class SquaresofaSortedArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i]= sc.nextInt();
		}
		Square_array(arr);

	}

	public static void Square_array(int[] arr) {
		// TODO Auto-generated method stub
		int n = arr.length;
		int[] sq= new int[n];
		for (int i = 0; i < sq.length; i++) {
			int s= arr[i];
			sq[i]= s*s;
		}
		Arrays.sort(sq);
		for (int i = 0; i < sq.length; i++) {
			System.out.print(sq[i]+" ");
		}
		
	}

}

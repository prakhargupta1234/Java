package Array_Assignment1;

import java.util.Scanner;

public class Reverse_Of_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i]= sc.nextInt();
		}
		Reverse_Array(arr);
	}

	public static void Reverse_Array(int[] arr) {
		// TODO Auto-generated method stub
		int n = arr.length;
		int i =0;
		int j = arr.length-1;
		while(i<j) {
			int temp = arr[i];
			arr[i]= arr[j];
			arr[j]= temp;
			i++;
			j--;
		}
		for (int j2 = 0; j2 < arr.length; j2++) {
			System.out.println(arr[j2]);
		}
		
	}

}

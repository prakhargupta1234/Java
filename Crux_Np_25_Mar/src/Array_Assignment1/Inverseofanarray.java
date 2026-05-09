package Array_Assignment1;

import java.util.Scanner;

import Lec7.Reverse_Array;

public class Inverseofanarray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i]= sc.nextInt();
		}
		Reverse_Array(arr);
	}

	public  static void Reverse_Array(int[] arr) {
		int l = arr.length;
		int[] arr1= new int[arr.length];
		for (int i = 0; i < arr.length; i++) {
			int n = (l-i)%l;
			arr1[n]= arr[i];
		}
		for (int i = 0; i < arr1.length; i++) {
			System.out.print(arr1[i]);
		}
		
	}
}

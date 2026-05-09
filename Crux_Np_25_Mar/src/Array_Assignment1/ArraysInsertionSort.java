package Array_Assignment1;

import java.util.Scanner;

import Lec9.sorting;

public class ArraysInsertionSort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr=new  int[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		Sort(arr);
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i]+" ");
		}

	}
	public static void Sort(int[] arr) {
		for (int i = 1; i < arr.length; i++) {
			InsertLastElement(arr, i);
		}
	}
	public static void InsertLastElement(int[] arr, int i) {
		int j = i-1;
		int item = arr[i];
		while (j>=0 && arr[j]>item) {
			arr[j+1]= arr[j];
			arr[j]= item;
			j--;
		}
	}

}

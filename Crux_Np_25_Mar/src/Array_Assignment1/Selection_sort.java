package Array_Assignment1;

import java.util.Scanner;

public class Selection_sort {

	public static void main(String[] args) {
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
		for (int i = 0; i < arr.length; i++) {
			int min  =ithminelement(arr, i);
			int temp= arr[i];
			arr[i]=arr[min];
			arr[min] = temp;
		}
	}
	public static int ithminelement(int[] arr, int i) {
		int min = i;
		for (int j = i+1; j < arr.length; j++) {
			if (arr[j]<min) {
				min=j;
			}
		}
		return min;
	}

}

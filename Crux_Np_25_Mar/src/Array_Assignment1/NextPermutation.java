package Array_Assignment1;

import java.util.Scanner;

public class NextPermutation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		Permutation(arr);
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i]+" ");
		}
	}

	public static void Permutation(int[] arr) {
		int p=0;
		for (int i = arr.length-2; i >=0; i--) {
			if (arr[i+1]>arr[i]) {
				p=i;
				break;
			}
		}
		int q=0;
		for (int i = arr.length-1; i >=0; i--) {
			if (arr[p]<arr[i]) {
				q=i;
				break;
			}
		}
		if (p==0&&q==0) {
			Reverse(arr, 0, arr.length-1);
		}
		int temp = arr[p];
		 arr[p]= arr[q];
		 arr[q]=temp;
		 Reverse(arr, p+1, arr.length-1);
		 
		
	}

	public static void Reverse(int[] arr, int i, int j) {
		while (i<=j) {
			int temp = arr[i];
			arr[i]= arr[j];
			arr[j]= temp;
			i++;
			j--;
		}
	}
}

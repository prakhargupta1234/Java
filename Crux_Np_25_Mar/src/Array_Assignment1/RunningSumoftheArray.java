package Array_Assignment1;

import java.util.Scanner;

public class RunningSumoftheArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr=new  int[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		int [] a= sum(arr);
		for (int i = 0; i < a.length; i++) {
			System.out.print(a[i]+" ");
		}

	}
	public static int[] sum (int[] arr)
	{
		int[] arrsum= new int [arr.length];
		arrsum[0]= arr[0];
	
		for (int i = 1; i < arrsum.length; i++) {
			arrsum[i]= arrsum[i-1]+arr[i];
			
		}
		return arrsum;
	}

}

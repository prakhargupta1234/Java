package Lec7;

import java.util.Scanner;

public class userniput {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		int[] arr= new int[n];
		int i =0;
		while(i<n){    // i<arr.length()
			arr[i]= sc.nextInt();
			i++;
		}
		
		int j =0;
		while(j<n)  // j<arr.length()
		{
			System.out.println(arr[j]);
			j++;
		}

	}

}

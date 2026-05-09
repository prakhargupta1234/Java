package Contest;

import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class Expensive_Buying {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int t= sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			int k = sc.nextInt();
			Integer [] arr= new Integer[n];
			for (int j = 0; j < arr.length; j++) {
				arr[j]= sc.nextInt();
			}
			System.out.println(Expensive_Buying(arr, n ,k));
			
		}
	}

	private static int  Expensive_Buying(Integer[] arr, int n, int k) {
		Arrays.sort(arr, Collections.reverseOrder());
		
		int sum =0;
		for (int i = 0; i < k; i++) {
			sum = sum + arr[i];
		}
		
		return sum;
	}

}

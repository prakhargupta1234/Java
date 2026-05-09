package Contest;

import java.util.Scanner;

public class Prime_Sum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int t= sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			int[] arr= new int[n];
			for (int j = 0; j < arr.length; j++) {
				arr[j]= sc.nextInt();
			}
			System.out.println(Prime_Sum(arr,n));
		}

	}

	private static int  Prime_Sum(int[] arr, int n) {
		int c=0;
		for (int i = 0; i < arr.length; i++) {
			for (int j = i+1; j < arr.length; j++) {
				if (isprime(arr[i]+ arr[j])) {
					c++;
				}
			}
		}
		
		return c;
	}

	private static boolean isprime(int i) {
		
		int c=0;
		for (int j = 2; j < i; j++) {
			if (i%j==0) {
				c++;
				break;
			}
		}
		
		if (c>0) {
			return false;
		}else {
			return true;
		}
	}

}

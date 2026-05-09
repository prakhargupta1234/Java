package Contest;

import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class Cake_Collection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i <t; i++) {
			int n=sc.nextInt();
			int m = sc.nextInt();
			Long []arr= new Long[n];
			for (int j = 0; j < arr.length; j++) {
				arr[j]= sc.nextLong();
				
			}
			System.out.println(Cake_Collection(n,m,arr));
		}
	}

	private static long Cake_Collection(int n, int m, Long[] arr) {
	
		Arrays.sort(arr,Collections.reverseOrder());
		int run = Math.min(n, m);
		long ans=0;
		for (int i = 0; i <run; i++) {
			ans= ans+(arr[i]*(m-i));
		}
		return ans;
	}

}

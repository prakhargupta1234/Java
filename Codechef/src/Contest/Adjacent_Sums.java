package Contest;

import java.util.Arrays;
import java.util.Scanner;

public class Adjacent_Sums {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int  t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			long[] arr=new long[n];
			for (int j = 0; j < arr.length; j++) {
				arr[j]= sc.nextLong();
			}
			System.out.println(Adjacent_Sums(n,arr));
		}
	}

	private static long Adjacent_Sums(int n, long[] arr) {
		
		
		if (n==0) {
			return 0;
		}
		
		  long[][] ans = new long[n][2];
	        for (int i = 0; i < n; i++) {
	            Arrays.fill(ans[i], -1);
	        }

	        ans[0][0] = arr[0];
	        if (n > 1) {
	        	ans[1][0] = ans[0][0] + arr[1];
	        	ans[1][1] = Math.abs(arr[0] - arr[1]);
	        }

	        for (int i = 2; i < n; i++) {
	        	ans[i][0] = Math.min(ans[i - 1][0], ans[i - 1][1]) + arr[i];
	        	ans[i][1] = ans[i - 2][0] + Math.abs(arr[i - 1] - arr[i]);
	        }

	        return Math.min(ans[n - 1][0], ans[n - 1][1]);
	    }
}
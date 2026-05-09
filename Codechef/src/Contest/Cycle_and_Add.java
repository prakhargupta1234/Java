package Contest;

import java.util.*;

public class Cycle_and_Add {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int t = sc.nextInt();

		for (int k = 0; k < t; k++) {
			
			int n = sc.nextInt();
			
			int c = sc.nextInt();

			long[] arrB = new long[n];
			long[] arrD = new long[n];

			for (int i = 0; i < n; i++) {
				
				arrB[i] = sc.nextLong();
			}
			for (int i = 0; i < n; i++) {
				
				arrD[i] = sc.nextLong();
			}

			long cost = Cycle_and_Add(n, c, arrB, arrD);
			System.out.println(cost);
		}
		
	}

	public static long Cycle_and_Add(int n, int c, long[] arrB, long[] arrD) {
	    long mintotal = Long.MAX_VALUE;

	   
	    long[] minB = new long[n];
	    for (int i = 0; i < n; i++) {
	        long minval = Long.MAX_VALUE;
	        for (int k = 0; k < n; k++) {
	            int idx = (i - k + n) % n;
	            minval = Math.min(minval, arrB[idx]);
	        }
	        minB[i] = minval;
	    }

	    for (int s = 0; s < n; s++) {
	        long total = (long) s * c;
	        for (int i = 0; i < n; i++) {
	           
	            int idx = (i - s + n) % n;
	            total += arrD[i] * minB[idx];
	        }
	        mintotal = Math.min(mintotal, total);
	    }

	    return mintotal;
	}
}

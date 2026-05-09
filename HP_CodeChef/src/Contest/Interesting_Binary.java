package Contest;

import java.util.Scanner;

public class Interesting_Binary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			int[] arr = new int[n];
			for (int j = 0; j < arr.length; j++) {
				arr[j] = sc.nextInt();
			}
			System.out.println(Interesting_Binary(arr, n));
		}
	}

	 private static long Interesting_Binary(int[] arr, int n) {
			
			if (n<2) {
				return 0;
			}
			
			 long val = Long.MAX_VALUE / 2;

		        long z0 = 0;
		        long o1 = 1;

		        for (int i = 1; i < n; i++) {
		            int perv0 = arr[i-1];
		            int prev1 = arr[i-1] + 1;
		            
		            int cv0 = arr[i];
		            int cv1 = arr[i] + 1;
		            
		            long cost0;
		            if (cv0 == perv0) {
		                cost0 = val;
		            } else {
		                cost0 = z0;
		            }
		            
		            long costt1;
		            if (cv0 == prev1) {
		                costt1 = val;
		            } else {
		                costt1 = o1;
		            }
		            
		            long curr0 = Math.min(cost0, costt1);

		            if (cv1 == perv0) {
		                cost0 = val;
		            } else {
		                cost0 = z0;
		            }
		            
		            if (cv1 == prev1) {
		                costt1 = val;
		            } else {
		                costt1 = o1;
		            }
		            
		            long minp = Math.min(cost0, costt1);
		            
		            long curr1;
		            if (minp == val) {
		                curr1 = val;
		            } else {
		                curr1 = 1 + minp;
		            }

		            z0 = curr0;
		            o1 = curr1;
		        }

		        return Math.min(z0, o1);
		}
	}
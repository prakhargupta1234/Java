package TwoDArrayAssignment;

import java.util.Scanner;

public class KTHROOT {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			long n = sc.nextLong();
			long k = sc.nextLong();
			System.out.println(KTHROOT(n,k));
		}
		
	}

	public  static long  KTHROOT(long n, long k) {
		
		long high=n;
		long low=1;
		long ans=0;
		while(low<=high) {
			long mid= (high+low)/2;
			if (Math.pow(mid, k)<=n) {
				ans= mid;
				low= mid+1;
			}else {
				high=mid-1;
			}
		}
		
		return ans;
	}
}

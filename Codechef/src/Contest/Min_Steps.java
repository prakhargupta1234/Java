package Contest;

import java.util.Scanner;

public class Min_Steps {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc= new Scanner(System.in);
		int t= sc.nextInt();
		for (int i = 0; i < t; i++) {
			long n = sc.nextLong();
			long d= sc.nextLong();
			
			System.out.println(Min_Steps(n,d));
			
		}
	}

	private static long Min_Steps(long n, long d) {
		
		long res=-1;
		
		
		for (int i = 0; i <63 ; i++) {
			long p=1L << i;
			if (p>n) {
				break;
			}
			
			long rem = n-p;
			
			if (rem<0||rem%d!=0 ) {
				continue;
			}
			
			long yd= rem/d;
			long q= yd>>i;
			long rr= yd&((1L << i) - 1); 
			long s= i+q+Long.bitCount(rr);
			
			if (res==-1||s<res) {
				res= s;
			}
		}
		return res;
	}

}

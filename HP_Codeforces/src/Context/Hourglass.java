package Context;
	
	import java.util.Scanner;
	
	public class Hourglass {
	
		public static void main(String[] args) {
			// TODO Auto-generated method stub
			Scanner sc = new Scanner(System.in);
			int t = sc.nextInt();
			for (int i = 0; i < t; i++) {
				long s = sc.nextLong();
				long k = sc.nextLong();
				long m = sc.nextLong();
				System.out.println(Hourglass(s, k, m));
			}
		}
	
		private static long Hourglass(long s, long k, long m) {
			long n = m / k;
			long lflip = m % k;
	
			if (n == 0) {
				return Math.max(0, s - m);
			}
	
			long aflip;
			if (k >= s) {
				lflip = s;
			} else {
	
				if (n % 2 == 1) {
					lflip = k;
				} else {
					lflip = s - k;
				}
			}
	
			return Math.max(0, lflip - lflip);
	
		}
	
	}

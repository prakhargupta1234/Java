package Lec20;

public class Prime_Sieve {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n =121;
		System.out.println(Prime(n));
	}
	public static int  Prime(int n) {
		if (n<2) {
			return 0;
		}
		int[] prime = new int[n];
		prime[0]=1;
		prime[1]=1;
		for (int i = 2; i*i< prime.length; i++) {
			if (prime[i]==0) {
				for (int j = 2; i*j < prime.length; j++) {
					prime[i*j]=1;
				}
			}
		}
		int c =0;
		for (int i = 2; i < prime.length; i++) {
			if (prime[i]==0) {
				c++;
			}
		}
		return c;
	}

}

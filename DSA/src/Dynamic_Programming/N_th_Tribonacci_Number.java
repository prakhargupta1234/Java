package Dynamic_Programming;

import java.util.Arrays;

public class N_th_Tribonacci_Number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=25;
		
		int[] dp = new int[n+1];
		Arrays.fill(dp, -1);
		System.out.println(N_th_Tribonacci_Number(n,dp));
	}

	public static int N_th_Tribonacci_Number(int n, int[] dp) {
		if (n==2|| n==1) {
			return 1;
		}
		if (n==0) {
			return 0;
		}
		if (dp[n]!=-1) {
			return dp[n];
		}
		
		int f1=N_th_Tribonacci_Number(n-1,dp);
		int f2=N_th_Tribonacci_Number(n-2,dp);
		int f3=N_th_Tribonacci_Number(n-3,dp);
		
		return dp[n]=f1+f2+f3;
		
	}
}

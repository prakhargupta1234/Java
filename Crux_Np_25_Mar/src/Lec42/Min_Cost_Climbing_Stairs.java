package Lec42;

import java.util.Arrays;

public class Min_Cost_Climbing_Stairs {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {10,15,20};
		int[] dp=new  int[arr.length];
		Arrays.fill(dp, -1);
		//int zero= Min_Cost_Climbing_Stairs(arr, 0,dp);
		//int one= Min_Cost_Climbing_Stairs(arr, 1, dp);
		//System.out.println(Math.min(zero, one));
		System.out.println(Mincost(arr));
	}
	 public static int Min_Cost_Climbing_Stairs(int[] cost, int i, int[] dp) {//top down
	        if (i>= cost.length) {
				return 0;
			}
	        if (dp[i]!=-1) {
				return dp[i];
			}
	        
	        int f= Min_Cost_Climbing_Stairs(cost, i+1,dp);
	        int s= Min_Cost_Climbing_Stairs(cost, i+2,dp);
	        return dp[i]= Math.min(f, s)+cost[i];
	 }
	 
	 //bottom up
	 
	 public static int Mincost(int [] arr) {
		 int[] dp = new int[arr.length];
		 dp[0]= arr[0];
		 dp[1]= arr[1];
		 for (int i = 2; i < dp.length; i++) {
			dp[i]= Math.min(dp[i-1], dp[i-2])+arr[i];
		}
		
		 return Math.min(dp[dp.length-1], dp[dp.length-2]);
	 }
}

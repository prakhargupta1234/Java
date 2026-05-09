package Lec44;

public class Minimum_Falling_Path_Sum_II {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] matrix = { { 2, 1, 3 }, { 6, 5, 4 }, { 7, 8, 9 } };
		int ans = Integer.MAX_VALUE;
		Integer[][] dp = new Integer[matrix.length][matrix[0].length];
		for (int i = 0; i < matrix[0].length; i++) {
			ans= Math.min(ans, Minimum_Falling_Path_Sum(matrix, 0, i, dp));
		}
		System.out.println(ans);
	}

	public static int Minimum_Falling_Path_Sum(int[][] matrix, int cr, int cc, Integer[][] dp) {
		if (cr==matrix.length-1) {
			return matrix[cr][cc];
		}
		if (dp[cr][cc]!= null) {
			return dp[cr][cc];
		}
		
		int ans = Integer.MAX_VALUE;
		for (int col = 0; col < matrix[0].length; col++) {
			if (cc!=col) {
				ans= Math.min(ans, Minimum_Falling_Path_Sum(matrix, cr+1, col, dp));
			}
			
		}
		
		return dp[cr][cc]= ans+matrix[cr][cc];
	}

}

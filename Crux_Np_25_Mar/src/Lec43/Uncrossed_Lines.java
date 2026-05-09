package Lec43;

public class Uncrossed_Lines {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	public static int LCSBU(String text1, String text2) {
		int[][] dp=new int[text1.length()][text2.length()];
		
		for (int i = 1; i < dp.length; i++) {
			for (int j = 1; j < dp[0].length; j++) {
				if (text1.charAt(i-1)== text2.charAt(j-1)) {
					dp[i][j]= 1+dp[i-1][j-1];
				}else {
					int f= dp[i][j-1];
					int s= dp[i-1][j];
					dp[i][j]= Math.max(f, s);
				}
			}
		}
		
		return dp[dp.length-1][dp[0].length-1];
	}
}

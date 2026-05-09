package Dynamic_Programming;

public class Is_Subsequence {
	public static void main(String[] args) {
		String s1="acb";
		String s2="ahbgdc";
		System.out.println(LCSBU(s1, s2));
		
		
	}
	
	public static boolean LCSBU(String text1, String text2) {
		
		String ans="";
		int[][] dp=new int[text1.length()+1][text2.length()+1];
		
		for (int i = 1; i < dp.length; i++) {
			for (int j = 1; j < dp[0].length; j++) {
				if (text1.charAt(i-1)== text2.charAt(j-1)) {
					ans=ans+ text1.charAt(i-1);
					dp[i][j]= 1+dp[i-1][j-1];
				}else {
					int f= dp[i][j-1];
					int s= dp[i-1][j];
					dp[i][j]= Math.max(f, s);
				}
			}
		}
		
		return dp[text1.length()][text2.length()] == text1.length();
		
		
	}
}

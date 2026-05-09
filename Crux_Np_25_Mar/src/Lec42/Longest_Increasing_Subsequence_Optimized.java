package Lec42;

public class Longest_Increasing_Subsequence_Optimized {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}
	public int Longest_Increasing_Subsequence_O_N2(int[] arr) {
		int[] dp = new int[arr.length];
		dp[0]=arr[0];
		int len=1;
		for (int i = 0; i < dp.length; i++) {
			if (arr[i]>=dp[len-1]) {
				dp[len]=arr[i];
				len++;
			}else {
				int idx= BinarySearch(dp,0,len-1,arr[i]);
				dp[idx]=arr[i];
			}
		}
		return len;
		
	}
	private int BinarySearch(int[] dp, int si, int ei, int item) {
		// TODO Auto-generated method stub
		int ans=0;
		while (si<=ei) {
			int mid= (si+ei)/2;
			 if (dp[mid]>=item) {
				 ans= mid;
				ei= mid-1;
			}else {
				si= mid+1;
			}
		}
		
		return ans;
	}
}

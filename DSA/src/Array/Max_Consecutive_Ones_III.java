package Array;

public class Max_Consecutive_Ones_III {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[]arr= {0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1};
		int k=3;
		System.out.println(Max_Consecutive_Ones_III(arr, k));
	}
	
    public static int Max_Consecutive_Ones_III(int[] arr, int k) {
        int si=0;
        int ei=0;
        int f=0;
        int ans=0;
        while (ei<arr.length) {
			if (arr[ei]==0) {
				f++;
			}
			while (f>k&&si<=ei) {
				if (arr[si]==0) {
					f--;
				}
				si++;
			}
			ans= Math.max(ans, ei-si+1);
			ei++;
			
		}
        
        return ans;
    }

}

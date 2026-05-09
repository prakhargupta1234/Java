package Array;

public class Max_Consecutive_Ones {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {1,1,0,1,1};
		System.out.println(Max_Consecutive_Ones(arr));
	}

	public static int Max_Consecutive_Ones(int[] nums) {
		int max= 0;
		int curr=0;
		for (int i = 0; i < nums.length; i++) {
			if (nums[i]==1) {
				curr++;
			}else {
				max= Math.max(max, curr);
				curr=0;
			}
		}
		
		max= Math.max(max, curr);
		
		return max;
	}
}

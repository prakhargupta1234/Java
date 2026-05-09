package SlidingWindow;

import java.util.List;

public class Minimum_Positive_Sum_Subarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	public int Minimum_Positive_Sum_Subarray(List<Integer> nums, int l, int r) {
		int [] arr= new int[nums.size()];
		for (int i = 0; i < arr.length; i++) {
			arr[i]= nums.get(i);
		}
		int minsum=Integer.MAX_VALUE;
		
		for (int i = 0; i < arr.length; i++) {
			int j = i;
			int sum =0;
			for (; j < arr.length; j++) {
				sum = sum +arr[j];
				if ((j-i+1)>=l&& (j-i+1)<=r) {
					if (sum>0) {
						minsum= Math.min(minsum, sum);
					}
					}
					
			}
			
		}
		
		if (minsum==Integer.MAX_VALUE) {
			return -1;
		}else {
			return minsum;
		}
	}

}

package BitManipulation;

import java.util.Arrays;

public class LongestSubarrayWithMaximumBitwiseAND {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = { 1, 2, 3, 3, 2, 2 };
		System.out.println(LongestSubarray(arr));
	}

	public static int LongestSubarray(int[] arr) {
		
		int max= arr[0];
		for (int i = 0; i < arr.length; i++) {   //find maximum element 
			if (arr[i]>max) {
				max= arr[i];
			}
		}
		
		int c = 0;
		int m = 0;
		for (int i = 0; i < arr.length; i++) {   //find maximum continuous occurenece 
			if (arr[i] == max) {
				c++;
			} else {
				m = Math.max(m, c);
				c = 0;
			}
		}
		m = Math.max(m, c);
		return m;
	}

}

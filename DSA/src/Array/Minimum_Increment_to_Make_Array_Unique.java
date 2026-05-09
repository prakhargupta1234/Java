package Array;

import java.util.Arrays;

public class Minimum_Increment_to_Make_Array_Unique {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	public static int Minimum_Increment_to_Make_Array_Unique(int[] arr) {
		
		Arrays.sort(arr);
		int c=0;
		int num=0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i]>=num) {
				num = arr[i]+1;
			}else {
				c=c+(num-arr[i]);
				num = num+1;
			}
		}
		
		return c;
	}

}

package BitManipulation;

import java.util.*;

public class Singlr_NumberII {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = { 2, 2, 3, 2 };
		System.out.println(SingleNumber(arr));
	}

	public static int SingleNumber(int[] arr) {
		Arrays.sort(arr);
		
		for (int i =1; i < arr.length; i+=3) {
			
			if (arr[i]!= arr[i-1]) {
				return arr[i-1];
			}
		}
		return arr[arr.length-1];
	}
}

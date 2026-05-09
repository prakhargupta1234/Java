package Hashing;

import java.time.Period;
import java.util.Arrays;


public class Frequency_of_the_Most_FrequentElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = { 1, 2, 4 };
		int k = 5;
		System.out.println(FrequentElement(arr, k));
	}

	public static int FrequentElement(int[] arr, int k) {
		Arrays.sort(arr);
		int[] prefix = new int[arr.length];
		prefix[0] = arr[0];
		for (int i = 1; i < prefix.length; i++) {
			prefix[i] = arr[i] + prefix[i - 1];
		}

		int result = 0;

		for (int target_idx = 0; target_idx < prefix.length; target_idx++) {

			result = Math.max(result, binary(target_idx, k , arr, prefix));
		}
		
		return result;
	}

	public static int binary(int target_idx, int k, int[] arr, int[] prefix) {
		
		int target= arr[target_idx];
		int l= 0;
		int h= target_idx;
		int best= target_idx;
		while (l<=h) {
			int mid =l+(h-l)/2;
			long count =(target_idx-mid+1);
			long window=  count*target;
			long currsum= prefix[target_idx]- prefix[mid]+arr[mid];
			long op= window- currsum;
			
			if (op>k) {
				
				l= mid+1;
			}else {
				best= mid;
				h= mid-1;
			}
			
			
			
		}
		
		return target_idx- best+1;
	}

}

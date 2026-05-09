package Heap;

import java.util.Collections;
import java.util.PriorityQueue;

public class Minimum_Size_Subarray_Sum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int[] arr= {1,1,1,1,1,1,1,1};
int target= 11;
System.out.println(Minimum_Size_Subarray_Sum(target, arr));
	}

	public static int Minimum_Size_Subarray_Sum(int target, int[] arr) {
		
		int sum=0;
		int minlen= Integer.MAX_VALUE;
		int si=0;
		for (int ei = 0; ei < arr.length; ei++) {
			sum = sum + arr[ei];
			
			while (sum>= target) {
				int len = ei-si+1;
				if (len <minlen) {
					minlen= len;
				}
				
				sum = sum- arr[si];
				si++;
			}
		}
		
		if (minlen== Integer.MAX_VALUE) {
			return 0;
		}else {
			return minlen;
		}
	}
}

package Lec11;

public class leetcode_Search_in_Rotated_Sorted_Array {

	public static void main(String[] args) {
		int[] arr = {4,5,6,7,0,1,2};
		int item =0;
		System.out.println(search(arr,item));
	}
	public static int  search(int[] arr, int item ) {
		int low=0;
		int high=arr.length-1;
		
		while (low<=high) {
			int mid = (low+high)/2;
			if(arr[mid]== item) {
				return mid;
			}else if (arr[mid]>= arr[low]) {  //upper line 
				if (arr[low]<=item && item<arr[mid]) {
					high = mid-1;
				} else {
					low = mid +1;

				}
				
			}else {
				if (arr[high]>=item && item>arr[mid]) {
					low= mid +1;
				} else {
					high = mid-1;

				}
			}
		}
		return -1;
		
	}
}

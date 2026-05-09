package BinarySearch;

public class FindMinimuminRotatedSortedArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = { 4,5,6,7,0,1,2};
		System.out.println(FindMinimum(arr));
	}

	public static int FindMinimum(int[] arr) {
		int min= arr[0];
		int low= 0;
		int high = arr.length-1;
		while (low<high) {
			int mid = (low +high)/2;
			
			if (arr[mid]<= min) {
				min = arr[mid];
			
				high= mid -1;
			}else {
				low= mid+1;
			}
		}
		
		return min;
		
	}

}

package Recursion;

public class reverse_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {1,2,3,4,5};
	//	Reverse(arr, 0, arr.length-1);
		Reverse2(arr, 0, arr.length);
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i]+" ");
		}
	}
	
	public static void Reverse(int[] arr, int i, int j) {
		if (i>=j) {
			return;
		}
		swap(arr, i,j);
		Reverse(arr, i+1, j-1);
	}

	
	
	public static void Reverse2(int[] arr, int i, int n) {
		if (i>=n/2) {
			return;
		}
		swap(arr, i,n-i-1);
		
		
		Reverse2(arr, i+1,n);
	}
	
	
	public static void swap(int[] arr, int i, int j) {
		
		int temp = arr[i];
		arr[i]= arr[j];
		arr[j]= temp;
		
	
	}

}

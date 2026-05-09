package Lec8;

public class Product_OF_Array_Self {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		long[] arr = {1,2,3,4};
		long[] re= product(arr);
		for (int i = 0; i < arr.length; i++) {
			System.out.print(re[i]+" ");
		}
		

	}
	
	public static long[] product(long[] arr) {
		int n = arr.length;
		long[] left = new long[n];
		left[0]=1;
		for (int i = 1; i < left.length; i++) {
			left[i]=left[i-1]* arr[i-1] ;
		}
		
		
		long[] right = new long[n];
		right[n-1]=1;
		for (int i = n-2; i >=0; i--) {
			right[i]=right[i+1] * arr[i+1] ;
		}

		for (int i = 0; i < left.length; i++) {
			left[i] = left[i]* right[i];
		}
		return left;
		
	}
	

}

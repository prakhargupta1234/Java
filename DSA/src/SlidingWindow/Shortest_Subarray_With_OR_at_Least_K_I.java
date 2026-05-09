package SlidingWindow;

public class Shortest_Subarray_With_OR_at_Least_K_I {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	public static int Shortest_Subarray_With_OR_at_Least_K_I(int[] arr, int k) {

		int minlen = Integer.MAX_VALUE;
		for (int i = 0; i < arr.length; i++) {
			int xor=0;
			for (int j = i; j < arr.length; j++) {
				xor= xor^arr[j];
				
				if (xor>=k) {
					int len= j-i+1;
					if (len<minlen) {
						minlen= len;
					}
				}
			}
		}
		if (minlen== Integer.MAX_VALUE) {
			return -1;
		}else {
			return minlen;
		}
		
		
	}

}

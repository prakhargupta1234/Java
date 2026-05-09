package Lec27;

public class SubarrayProductLessThanK {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = { 1, 2, 1, 3, 4, 2 };
		int k = 10;
		System.out.println(SubarrayProduct(arr, k));
	}

	public static int SubarrayProduct(int[] arr, int k) {
		int si = 0;
		int ei = 0;
		//int n = arr.length;
		int p = 1;
		int ans = 0;
		while (ei < arr.length) {
			// growing
			p = p * arr[ei];

			// shrinking

			while (p >= k && si <= ei) {
				p = p / arr[si];
				si++;
			}
			//answer calculate
			ans = ans + (ei-si + 1);
			ei++;
		//	System.out.println( ans);

		}
		
		return ans;
	}

}

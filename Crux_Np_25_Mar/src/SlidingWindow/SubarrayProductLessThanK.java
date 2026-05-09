package SlidingWindow;

public class SubarrayProductLessThanK {
	public static void main(String[] args) {
		int[] arr= {10,5,2,6};
		int k =100;
		System.out.println(ProductLessThanK(arr, k));
	}
	public static int ProductLessThanK(int[] arr,int k) {
		int ans=0;
		int si=0;
		int ei=0;
		int p=1;
		
		while (ei<arr.length) {
			//growing
			
			p=p*arr[ei];
			
			//shrinking
			while (p>=k&&si<=ei) {
				p = p/arr[si];
				si++;
			}
			
			
			
			// ans calculate
			ans = ans+(ei-si+1);
			ei++;
			
		}
		return ans;
	}
}

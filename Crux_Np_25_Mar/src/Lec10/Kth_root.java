package Lec10;

public class Kth_root {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int  n = 10000; 
		int k =1;
		System.out.println(kthroot(n , k));
	}
	public static int  kthroot(int n , int k) {
		int low = 1;
		int high = n;
		int ans = 0;
		while(low<= high) 
		{
			int mid = (low + high)/2;
			if(Math.pow(mid, k)<=n) {
				ans = mid;
				low = mid+1;
			}else {
				high = mid -1;
			}
		}
		return ans;
	}

}

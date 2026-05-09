package Lec27;

public class MaximumsumOfWindowSizeK {

	public static void main(String[] args) {
		int[] arr= { 1, 2, 1, 3, 4, 2};
		int k =3;
		System.out.println(Maximumsum(arr, k));
	}

	public static int Maximumsum(int[] arr, int k) {

		//firat window
		int sum =0, ans=0;
		for (int i = 0; i < k; i++) {
			sum = sum + arr[i];
		}
		
		ans=sum;
		for (int i = k; i < arr.length; i++) {
			//grow
			sum = sum +arr[i];
			
			//shrink
			
			sum = sum - arr[i-k];
			
			//answer calculate
			
			ans =  Math.max(ans, sum);
		}
		
		return ans;
		
	}
}

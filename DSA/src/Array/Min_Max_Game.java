package Array;

public class Min_Max_Game {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {1,3,5,2,4,8,2,2};
		System.out.println(Min_Max_Game(arr));
	}

	public static int Min_Max_Game(int[] arr) {

		if (arr.length==1) {
			return arr[0];
		}
		
		int n = arr.length;
		while (n!=1) {
			int[] ans= new int[n/2];
			for (int i = 0; i < ans.length; i++) {
				if (i%2==0) {
					ans[i]=Math.min(arr[2 * i], arr[2 * i+1]);  
				}else {
					ans[i]=Math.max(arr[2 * i], arr[2 * i+1]);  
				}
			}
			n= ans.length;
			arr= ans;
		}
		
		return arr[0];
	}
}

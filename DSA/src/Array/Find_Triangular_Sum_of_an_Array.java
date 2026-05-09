package Array;

public class Find_Triangular_Sum_of_an_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {1,2,3,4,5};
		System.out.println(Find_Triangular_Sum_of_an_Array(arr));
	}

	public static int Find_Triangular_Sum_of_an_Array(int[] arr) {
		if (arr.length==1) {
			return arr[0];
		}
		int n = arr.length;
		int [] ans= new int[n-1];
		while (n!=1) {
			 ans= new int[n-1];
			for (int i = 0; i < n-1; i++) {
				ans[i]= (arr[i]+arr[i+1])%10;
				//System.out.println(ans[i]);
			}
			arr=ans;
			n= ans.length;
			
		}
		
		return arr[0];
	}
}

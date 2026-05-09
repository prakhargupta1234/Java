package Array;

public class Sort_Array_By_Parity_II {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = { 4, 2, 5, 7 };
	}

	public static int[] Sort_Array_By_Parity_II(int[] arr) {
		int i=0;
		int j= 1;
		int [] ans= new int[arr.length];
		
		for (int k = 0; k < ans.length; k++) {
			if (arr[k]%2==0) {
				ans[i]= arr[k];
				i+=2;
			}else {
				ans[j]=arr[k];
				j+=2;
			}
		}
		return ans;
	}
}

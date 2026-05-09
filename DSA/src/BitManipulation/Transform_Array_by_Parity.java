package BitManipulation;

import java.lang.reflect.Array;
import java.util.Arrays;

public class Transform_Array_by_Parity {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = { 4, 3, 2, 1 };
		int[] r = Transform_Array_by_Parity(arr);
		for (int i = 0; i < r.length; i++) {
			System.out.print(r[i] + " ");
		}
	}

	public static int[] Transform_Array_by_Parity(int[] arr) {
		
		int [] ans= new int [arr.length];
		
		for (int i = 0; i < arr.length; i++) {
			int x= arr[i];
			if ((x&1)!=0) {
				ans[i]=1;
			}else {
				ans[i]=0;
			}
		}
		
		Arrays.sort(ans);
		return ans;
	}

}

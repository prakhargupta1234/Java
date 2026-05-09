package Array;

import java.util.ArrayList;
import java.util.List;

public class Find_All_Duplicates_in_an_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = { 4, 3, 2, 7, 8, 2, 3, 1 };
		List<Integer> ll = new ArrayList<Integer>();
		Find_All_Duplicates_in_an_Array(arr, ll);
		System.out.println(ll);
	}

	public static void Find_All_Duplicates_in_an_Array(int[] arr, List<Integer> ll) {
		int n = arr.length;
		int [] c= new int[n+1];
		for (int i = 0; i < arr.length; i++) {
			int idx= arr[i];
			c[idx]++;
			
		}
		
		for (int i = 0; i < c.length; i++) {
			if (c[i]==2) {
				ll.add(i);
			}
		}
	}
}

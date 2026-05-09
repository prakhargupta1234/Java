package Array;

import java.util.ArrayList;
import java.util.List;

public class Find_All_Numbers_Disappeared_in_an_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> ll = new ArrayList<Integer>();
		int[] arr= {1,1};
		Find_All_Numbers_Disappeared_in_an_Array(arr, ll);
		System.out.println(ll);
	}

	public static void Find_All_Numbers_Disappeared_in_an_Array(int[] arr, List<Integer> ll) {
		int n = arr.length;
		boolean[] check= new boolean[n+1];
		for (int i = 0; i < arr.length; i++) {
			int idx= arr[i];
			check[idx]= true;
		}
		
		for (int i = 0; i < check.length; i++) {
			if (i!= 0&& check[i]==false) {
				ll.add(i);
			}
		}
	}
}

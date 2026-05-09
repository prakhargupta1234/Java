package BitManipulation;

import java.awt.print.Printable;
import java.util.*;

public class Subsets {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<List<Integer>> ans = new  ArrayList<List<Integer>>();
		List<Integer>  ll = new ArrayList<Integer>();
		int[] arr= {1,2,3};
		Subsets(arr, ll, ans);
		System.out.println(ans);
	}

	  public static void Subsets(int[] arr, List<Integer>  ll,List<List<Integer>> ans) {
	        int n = arr.length;
	        for (int i = 0; i <(1<<n); i++) {
				print(arr,i, ll,ans);
			}
	    }

	public static void print(int[] arr, int i, List<Integer> ll, List<List<Integer>> ans) {
		int pos=0;
		while (i>0) {
			if ((i&1)!=0) {
				ll.add(arr[pos]);
			}
			i>>=1;
	        pos++;
		}
		
		ans.add(new ArrayList<Integer>(ll));
		ll.clear();
		
	}
}

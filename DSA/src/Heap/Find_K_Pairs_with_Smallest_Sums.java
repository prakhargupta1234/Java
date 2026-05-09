package Heap;

import java.util.ArrayList;
import java.util.Collections;
import java.util.*;
import java.util.PriorityQueue;

public class Find_K_Pairs_with_Smallest_Sums {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr1 = { 1, 1, 2 };
		int[] arr2 = { 1, 2, 3 };
		int k = 2;

		System.out.println(Find_K_Pairs_with_Smallest_Sums(arr1, arr2, k));
	}
	class Pair  implements Comparable<Pair> {
		int sum = 0;
		int i = -1;
		int j = -1;
		public Pair(int sum, int i, int j){
			this.sum= sum;
			this.i= i;
			this.j= j;
		}
		@Override
		public int compareTo(Pair o) {
		    return Integer.compare(this.sum, o.sum); // ✅ use 'o'
		}
	}

	public static  List<List<Integer>> Find_K_Pairs_with_Smallest_Sums(int[] arr1, int[] arr2, int k) {
		PriorityQueue<Pair> q = new PriorityQueue<>();
		Find_K_Pairs_with_Smallest_Sums obj = new Find_K_Pairs_with_Smallest_Sums();
        
		for (int i = 0; i < arr1.length; i++) {
			for (int j = 0; j < arr2.length; j++) {
				int sum = arr1[i] + arr2[j];
				 q.add(new Pair(sum, i, j));
				 
			}
		}
		
		
		List<List<Integer>> ans= new ArrayList<List<Integer>>(); 
		for (int i = 0; i <k; i++) {
			List<Integer> ll = new ArrayList<Integer>();
			Pair min= q.poll();
			ll.add(arr1[min.i]);
			ll.add(arr2[min.j]);
			
			ans.add(new ArrayList<Integer>(ll));
		}

		return ans;
	}


	
}

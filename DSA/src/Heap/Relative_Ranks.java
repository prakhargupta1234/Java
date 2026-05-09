package Heap;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.PriorityQueue;

public class Relative_Ranks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {10,3,8,9,4};
		System.out.println(Arrays.toString(Relative_Ranks(arr)));
	}

	public static String[] Relative_Ranks(int[] arr) {
		PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> b[0] - a[0]);
		for (int i = 0; i < arr.length; i++) {
			pq.add(new int[] {arr[i],i});
		}
		
		String [] ans = new String[arr.length];
		int idx=1;
		
		for (int i = 0; i < arr.length; i++) {
			int[] val = pq.poll();
			int id= val[1];
			if (idx==1) {
				ans[id]="Gold Medal";
			}else if (idx==2) {
				ans[id]= "Silver Medal";
			}else if (idx==3) {
				ans[id]="Bronze Medal";
			}else {
				ans[id]= ""+idx;
			}
			idx++;
		}
		return ans;
	}
}

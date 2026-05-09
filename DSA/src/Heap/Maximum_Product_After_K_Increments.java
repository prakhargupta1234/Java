package Heap;

import java.util.PriorityQueue;

public class Maximum_Product_After_K_Increments {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {92,36,15,84,57,60,72,86,70,43,16};
		int k=62;
		System.out.println(Maximum_Product_After_K_Increments(arr, k));
	}
	
	
	public static int Maximum_Product_After_K_Increments(int[] arr, int k) {
		PriorityQueue<Integer> q = new PriorityQueue<Integer>();
		
		for (int i = 0; i < arr.length; i++) {
			q.add(arr[i]);
		}
		
		for (int i = 0; i < k; i++) {
			int min = q.poll();
			min= min+1;
			q.add(min);
		}
		long ans=1;
		long mod= 1000000007L;
		while (!q.isEmpty()) {
			int val= q.poll();
			ans= (ans*val)%mod;
		}
		
		return (int)(ans);
	}

}

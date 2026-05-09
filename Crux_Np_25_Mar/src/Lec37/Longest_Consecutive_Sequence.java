package Lec37;

import java.util.HashSet;

public class Longest_Consecutive_Sequence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = { 0,0,-1 };
		
		System.out.println(Longest_Consecutive_Sequence(arr));
	}

	public static int Longest_Consecutive_Sequence(int[] arr) {

		HashSet<Integer> set = new HashSet<Integer>();
		for (int i = 0; i < arr.length; i++) {
			set.add(arr[i]);
		}
		
		int ans=0;
		for (int i = 0; i <arr.length; i++) {
			int x= arr[i];
			if (!set.contains(x-1)) {
				int c=0;
				while (set.contains(x)) {
					set.remove(x);
					x++;
					c++;
				}
				ans= Math.max(ans, c);
			}
			
		}
		
		return ans;
	}
}

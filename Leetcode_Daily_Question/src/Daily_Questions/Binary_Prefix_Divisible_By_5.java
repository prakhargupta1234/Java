package Daily_Questions;

import java.util.ArrayList;

public class Binary_Prefix_Divisible_By_5 {

	public static void main(String[] args) {
		int[] arr = { 0, 1, 1 };
		System.out.println(prefixesDivBy5(arr));
	}

	public static ArrayList<Boolean> prefixesDivBy5(int[] nums) {
		ArrayList<Boolean> ll = new ArrayList<Boolean>();
		
		int n = 0;
		for (int i = 0; i < nums.length; i++) {
			n = n * 2 + nums[i];
			
			System.out.println(n);
			if (n % 5 == 0) {
				ll.add(true);
			} else {
				ll.add(false);
			}
		}
		return ll;
	}
}

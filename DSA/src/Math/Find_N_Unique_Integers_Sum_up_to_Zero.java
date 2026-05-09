package Math;

import java.util.ArrayList;
import java.util.List;

public class Find_N_Unique_Integers_Sum_up_to_Zero {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 5;
		int[] r = Find_N_Unique_Integers_Sum_up_to_Zero(n);
		for (int i = 0; i < r.length; i++) {
			System.out.print(r[i] + " ");
		}

	}

	public static int[] Find_N_Unique_Integers_Sum_up_to_Zero(int n) {
		List<Integer> ll = new ArrayList<Integer>();
		int c = 0;
		if (n % 2 != 0) {
			ll.add(0);
			c++;
		}

		int count = 0;
		int idx = 1;
		for (int i = c; i < n; i++) {
			if (i % 2 == 0) {
				ll.add(idx);
				count++;
			} else {
				ll.add(-idx);
				count++;
			}

			if (count == 2) {
				idx++;
				count = 0;
			}
		}

		int[] ans = new int[ll.size()];
		for (int i = 0; i < ans.length; i++) {
			ans[i] = ll.get(i);
		}

		return ans;

	}
}

package Array;

import java.util.ArrayList;
import java.util.List;

public class Minimum_Operations_to_Reduce_X_to_Zero {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {5,6,7,8,9};
		int x=4;
		System.out.println(Minimum_Operations_to_Reduce_X_to_Zero(arr, x));
	}

	public static int Minimum_Operations_to_Reduce_X_to_Zero(int[] arr, int x) {
		List<Integer> ll = new ArrayList<Integer>();

		for (int i = 0; i < arr.length; i++) {
			ll.add(arr[i]);
		}

		int c = x;
		int element = 0;
		while (true) {
			int n1 = ll.get(0);
			int n2 = ll.get(ll.size() - 1);
			if (n1 <= c || n2 <= c) {
				if (n1 > n2) {
					if (n1 <= c) {
						c = c - n1;
						ll.remove(0);
						element++;
					}
				} else {
					if (n2 <= c) {
						c = c - n2;
						ll.remove(ll.size() - 1);
						element++;
					}
				}

			}else {
				return -1;
			}
			if (c == 0) {
				return element;
			}

			
		}

	}
}

package Lec27;

import java.util.Deque;
import java.util.LinkedList;

public class SlidingWindowMaximum {

	public static void main(String[] args) {

		int[] arr = { 1, 3, -1, -3, 5, 3, 6, 7 };
		int k = 3;
		int[] r = WindowMaximum(arr, k);
		for (int i = 0; i < r.length; i++) {
			System.out.print(r[i] + " ");
		}

	}

	public static int[] WindowMaximum(int[] arr, int k) {

		Deque<Integer> q = new LinkedList<Integer>();
		
		int[] ans = new int[arr.length - k + 1];
		for (int i = 0; i < k; i++) {
			while (!q.isEmpty() && arr[q.getLast()] < arr[i]) {
				q.removeLast();
			}
			q.add(i);
		}
		
		int j = 0;// answer wale array ka index track
		ans[j++] = arr[q.getFirst()];

		for (int i = k; i < arr.length; i++) {
			// grow
			while (!q.isEmpty() && arr[q.getLast()] < arr[i]) {
				q.removeLast();
			}
			q.add(i);
			// shrink

			if (q.getFirst() == i - k) {
				q.removeFirst();
			}

			// answer

			ans[j++] = arr[q.getFirst()];

		}
		return ans;
	}
}

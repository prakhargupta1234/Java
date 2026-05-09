package Contest;

import java.util.ArrayList;
import java.util.Scanner;

public class Range_MEX {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			int k = sc.nextInt();
			int[] arr = new int[n];
			for (int j = 0; j < arr.length; j++) {
				arr[j] = sc.nextInt();
			}
			System.out.println(Range_MEX(n, k, arr));
		}
	}

	private static int Range_MEX(int n, int k, int[] arr) {
		int min = k + 1;
		int c = 0;
		boolean[] visited = new boolean[k + 1];
		ArrayList<Integer> ll = new ArrayList<>();

		for (int x : arr) {
			if (x == k) {

				int need = (k - c) + 1;
				min = Math.min(min, need);

				for (int val : ll) {
					visited[val] = false;
				}
				ll.clear();
				c = 0;
			} else if (x < k) {

				if (!visited[x]) {
					visited[x] = true;
					c++;
					ll.add(x);
				}
			}
		}

		int move = (k - c) + 1;
		min = Math.min(min, move);

		return min;
	}

}

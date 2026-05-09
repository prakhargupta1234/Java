package Solve;

import java.util.Collections;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Good_Kid {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			PriorityQueue<Integer> q = new PriorityQueue<Integer>();
			for (int j = 0; j < n; j++) {
				q.add(sc.nextInt());
			}
			int a = q.poll();
			a = a + 1;
			q.add(a);
			long ans = 1;
			while (!q.isEmpty()) {

				ans = ans * q.poll();

			}
			System.out.println(ans);

		}
	}

}

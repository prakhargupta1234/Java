package Contest;

import java.util.ArrayList;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Lexicographically_Minimum_Tree_Traversal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			int[] arrv = new int[n + 1];
			for (int j = 1; j <= n; j++) {
				arrv[j] = sc.nextInt();
			}

			ArrayList<Integer>[] arrj = new ArrayList[n + 1];
			for (int j = 1; j <= n; j++) {
				arrj[j] = new ArrayList<>();
			}

			for (int j = 0; j < n - 1; j++) {
				int u = sc.nextInt();
				int v = sc.nextInt();
				arrj[u].add(v);
				arrj[v].add(u);
			}
			Lexicographically_Minimum_Tree_Traversal(n, arrv, arrj);
		}
	}

	private static void Lexicographically_Minimum_Tree_Traversal(int n, int[] arrv, ArrayList<Integer>[] arrj) {
		PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> {
			if (arrv[a] != arrv[b]) {
				return arrv[a] - arrv[b];
			}
			return a - b;
		});

		boolean[] check = new boolean[n + 1];
		ArrayList<Integer> ans = new ArrayList<>();

		check[1] = true;
		ans.add(arrv[1]);

		for (int arr : arrj[1]) {
			pq.add(arr);
		}

		while (!pq.isEmpty()) {
			int val = arrv[pq.peek()];
			ArrayList<Integer> list = new ArrayList<>();
			
			while (!pq.isEmpty() && arrv[pq.peek()] == val) {
				list.add(pq.poll());
			}

			int curr = list.get(0);
			for (int k = 1; k < list.size(); k++) {
				if (checkBetter(list.get(k), curr, arrv, arrj, check, pq, list)) {
					curr = list.get(k);
				}
			}

			check[curr] = true;
			ans.add(arrv[curr]);

			for (int arr : arrj[curr]) {
				if (!check[arr]) {
					pq.add(arr);
				}
			}

			for (int node : list) {
				if (node != curr) {
					pq.add(node);
				}
			}
		}

		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < ans.size(); i++) {
			if (i > 0) {
				sb.append(" ");
			}
			sb.append(ans.get(i));
		}
		System.out.println(sb);
	}

	private static boolean checkBetter(int u, int v, int[] arrv, ArrayList<Integer>[] arrj, boolean[] check, PriorityQueue<Integer> pq, ArrayList<Integer> list) {
		PriorityQueue<Integer> pq1 = new PriorityQueue<>((a, b) -> arrv[a] != arrv[b] ? arrv[a] - arrv[b] : a - b);
		PriorityQueue<Integer> pq2 = new PriorityQueue<>((a, b) -> arrv[a] != arrv[b] ? arrv[a] - arrv[b] : a - b);

		boolean[] check1 = check.clone();
		boolean[] check2 = check.clone();

		for (int node : pq) {
			pq1.add(node);
			pq2.add(node);
		}
		for (int node : list) {
			if (node != u) pq1.add(node);
			if (node != v) pq2.add(node);
		}

		check1[u] = true;
		for (int arr : arrj[u]) {
			if (!check1[arr]) pq1.add(arr);
		}

		check2[v] = true;
		for (int arr : arrj[v]) {
			if (!check2[arr]) pq2.add(arr);
		}

		while (!pq1.isEmpty()) {
			int val1 = arrv[pq1.peek()];
			int val2 = arrv[pq2.peek()];

			if (val1 != val2) return val1 < val2;

			int curr1 = pq1.poll();
			check1[curr1] = true;
			for (int arr : arrj[curr1]) {
				if (!check1[arr]) pq1.add(arr);
			}

			int curr2 = pq2.poll();
			check2[curr2] = true;
			for (int arr : arrj[curr2]) {
				if (!check2[arr]) pq2.add(arr);
			}
		}
		return false;
	}
}
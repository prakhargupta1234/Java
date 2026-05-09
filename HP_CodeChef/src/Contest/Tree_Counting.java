package Contest;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Tree_Counting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			ll = new ArrayList<>();
			for (int j = 0; j <= n; j++) {
				ll.add(new ArrayList<>());
			}
			for (int j = 0; j < n - 1; j++) {
				int u = sc.nextInt();
				int v = sc.nextInt();
				ll.get(u).add(v);
				ll.get(v).add(u);
			}
			Tree_Counting(n, ll);

		}
	}

	private static void Tree_Counting(int n, ArrayList<ArrayList<Integer>> ll) {

		long[] ans = dfs(1, 0);

		StringBuilder sb = new StringBuilder();
		for (int k = 1; k <= n; k++) {
			long val = (k < ans.length) ? ans[k] : 0;
			sb.append(val).append(" ");
		}
		System.out.println(sb);
	}


	public static long[] dfs(int u, int p) {
		long[] h = { 1 }; 
		long[] l = { 0 }; 

		for (int v : ll.get(u)) {
			if (v == p)
				continue;

			long[] sub = dfs(v, u);

			if (l.length < sub.length) {
				l = Arrays.copyOf(l, sub.length);
			}
			for (int i = 0; i < sub.length; i++) {
				l[i] = (l[i] + sub[i]) % mod;
			}

			long[] arr1 = Arrays.copyOf(sub, sub.length);
			if (arr1.length == 0)
				arr1 = new long[1];
			arr1[0] = 1; 

			long[] next = new long[h.length + arr1.length - 1];
			for (int i = 0; i < h.length; i++) {
				if (h[i] == 0)
					continue;
				for (int j = 0; j < arr1.length; j++) {
					next[i + j] = (next[i + j] + h[i] * arr1[j]) % mod;
				}
			}
			h = next;
		}

		
		long[] arr = new long[h.length + 1];
		for (int i = 0; i < h.length; i++) {
			long valH = h[i];
			long valL = (i < l.length) ? l[i] : 0;

			long res;
			if (i == 0)
				res = 1; 
			else
				res = (2 * valH - valL) % mod;

			if (res < 0)
				res += mod;
			arr[i + 1] = res; 
		}

		long[] total = Arrays.copyOf(arr, Math.max(arr.length, l.length));
		for (int i = 0; i < l.length; i++) {
			total[i] = (total[i] + l[i]) % mod;
		}

		return total;

	}

	static long mod = 998244353;
	static ArrayList<ArrayList<Integer>> ll;

}

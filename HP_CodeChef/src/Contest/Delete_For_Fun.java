package Contest;

import java.util.Scanner;

public class Delete_For_Fun {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
			int t = sc.nextInt();
			for (int i=0;i<t;i++) {
				int n = sc.nextInt();
				int k = sc.nextInt();
				String s = sc.next();
				solve(n, k, s);
			}
		
	}

	private static void solve(int n, int k, String s) {
		int idx = k - 1;

		if (s.charAt(idx) == '0') {
			System.out.println("-1");
			return;
		}

		int[] ans = new int[n];
		ans[0] = k;
		long score = 1;

		int l = (idx - 1 + n) % n;
		int r = (idx + 1) % n;
		boolean isPossible = true;

		for (int i = 2; i <= n; i++) {
			int vall = s.charAt(l) - '0';
			int valr = s.charAt(r) - '0';
			boolean  odd = (i % 2 != 0);

			int scl = odd ? vall : -vall;
			int scr = odd ? valr : -valr;

			boolean pickLeft;

			if (scl != scr) {
				pickLeft = scl > scr;
			} else {
				int nextL = s.charAt((l - 1 + n) % n) - '0';
				int nextR = s.charAt((r + 1) % n) - '0';

				int futureL = (!odd) ? nextL : -nextL;
				int futureR = (!odd) ? nextR : -nextR;

				pickLeft = futureL >= futureR;
			}

			if (pickLeft) {
				score += scl;
				ans[i - 1] = l + 1;
				l = (l - 1 + n) % n;
			} else {
				score += scr;
				ans[i - 1] = r + 1;
				r = (r + 1) % n;
			}

			if (score <= 0) {
				isPossible = false;
				break;
			}
		}

		if (isPossible) {
			StringBuilder sb = new StringBuilder();
			for (int i = 0; i < n; i++) {
				sb.append(ans[i]).append(i == n - 1 ? "" : " ");
			}
			System.out.println(sb);
		} else {
			System.out.println("-1");
		}
	}
}
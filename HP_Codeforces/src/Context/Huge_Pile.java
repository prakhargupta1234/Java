package Context;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Huge_Pile {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			long n = sc.nextLong();
			long k = sc.nextLong();
			System.out.println(Huge_Pile(n, k));
		}

	}

	private static int Huge_Pile(long n, long k) {
		if (n == k)
			return 0;
		if (k > n)
			return -1;

		Set<Long> set = new HashSet<>();
		set.add(n);
		int min = 0;

		while (!set.isEmpty()) {
			min++;
			Set<Long> next = new HashSet<>();

			for (long x : set) {
				long l = x / 2;
				long r = (x + 1) / 2;

				if (l == k || r == k) {
					return min;
				}

				if (l > k) {
					next.add(l);
				}
				if (r > k) {
					next.add(r);
				}
			}
			set = next;
		}

		return -1;
	}
}

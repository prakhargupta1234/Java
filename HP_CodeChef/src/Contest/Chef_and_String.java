package Contest;

import java.util.ArrayList;
import java.util.Scanner;

public class Chef_and_String {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			long k = sc.nextLong();
			String s = sc.next();
			System.out.println(Chef_and_String(n, k, s));
		}

	}

	private static long Chef_and_String(int n, long k, String s) {
		ArrayList<Character> ll = new ArrayList<Character>();
		for (int i = 0; i < s.length(); i++) {
			if (s.charAt(i) != 'I') {
				ll.add(s.charAt(i));
			}
		}

		int num = ll.size();
		if (num == 0) {
			return (long) n * k - 1;
		}

		int curr = 0;
		for (int i = 0; i < num - 1; i++) {
			if (ll.get(i) != ll.get(i + 1)) {
				curr++;
			}
		}

		long sc = n - 1 - curr;
		int permutate = 0;
		if (k > 1) {
			char chf = ll.get(0);
			char chl = ll.get(ll.size() - 1);

			if (chf == chl) {
				permutate = 1;
			} else {
				permutate = 0;
			}
		}
		long ans = k * sc;
		if (k > 1) {
			ans = ans + (k - 1) * permutate;
		}

		return ans;

	}
}
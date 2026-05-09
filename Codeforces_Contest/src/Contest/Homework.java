package Contest;

import java.util.Scanner;

public class Homework {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {

			int n = sc.nextInt();
			String a = sc.next();
			int m = sc.nextInt();
			String b = sc.next();
			String c = sc.next();
			System.out.println(Homework(n, a, m, b, c));
		}

	}

	public static String Homework(int n, String a, int m, String b, String c) {
		String ans= a;
		
		for (int i = 0; i < m; i++) {
			char ch = c.charAt(i);
			char add= b.charAt(i);
			if (ch=='V') {
				ans= add+ ans;
			}else {
				ans= ans+add;
			}
		}
		
		return ans;
	}

}

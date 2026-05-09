package Recursion_Assignment;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Boardpath_Count_Print {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int m = sc.nextInt();
		int n = sc.nextInt();
		PrintPath(n, m, 0, "");
		for (int i = 0; i < ll.size(); i++) {
			System.out.print(ll.get(i) + " ");
		}
		System.out.println();
		System.out.println(ll.size());
	}

	static List<String> ll = new ArrayList<String>();

	public static void PrintPath(int n, int m, int curr, String ans) {
		if (curr == n) {
			ll.add(ans);
			return;
		}

		if (curr > n) {
			return;
		}
		for (int dice = 1; dice <= m; dice++) {
			PrintPath(n, m, curr + dice, ans + dice);
		}
	}
}

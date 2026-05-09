package Recursion_Assignment;

import java.util.ArrayList;
import java.util.Scanner;

public class Maze_Path_D_Count {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int m = sc.nextInt();
		Path(0, 0, n - 1, m - 1, "");
		System.out.println(String.join(" ", ll));
		System.out.println(c);

	}

	static int c = 0;
	static ArrayList<String> ll = new ArrayList<>();

	public static void Path(int cr, int cc, int er, int ec, String ans) {

		if (cr == er && cc == ec) {
			c++;
			ll.add(ans);
			return;
		}

		if (cr > er || cc > ec) {
			return;
		}
		Path(cr + 1, cc, er, ec, ans + "V");
		Path(cr, cc + 1, er, ec, ans + "H");
		
		Path(cr + 1, cc+1, er, ec, ans + "D");
	}

}

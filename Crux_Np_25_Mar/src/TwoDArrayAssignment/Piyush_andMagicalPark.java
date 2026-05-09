package TwoDArrayAssignment;

import java.util.Scanner;

public class Piyush_andMagicalPark {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int m = sc.nextInt();
		int k = sc.nextInt();
		int s = sc.nextInt();
		char[][] arr = new char[n][m];

		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[0].length; j++) {
				arr[i][j] = sc.next().charAt(0);
			}
		}
		if (!Piyush_andMagicalPark(arr, n, m, k, s)) {
			System.out.println("NO");
			// System.out.println(s);
		}
		// else {
//			System.out.println("NO");
//		}

	}

	public static boolean Piyush_andMagicalPark(char[][] arr, int n, int m, int k, int s) {

		// .-->-2
		// *-->+5
		// #--> next row
		// System.out.println(s);

		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[0].length; j++) {

				if (arr[i][j] == '#') {
					break;
				}
				if (j != m - 1) {
					s = s - 1;

				}
				if (arr[i][j] == '*') {
					s = s + 5;
				} else if (arr[i][j] == '.') {
					s = s - 2;
				}

				if (s < k) {
					return false;
				}
			}
		}

		System.out.println("YES");
		System.out.println(s);
		return true;

	}
}

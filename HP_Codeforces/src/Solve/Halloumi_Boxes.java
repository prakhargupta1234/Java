package Solve;

import java.util.Scanner;

public class Halloumi_Boxes {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			int k = sc.nextInt();
			int[] arr = new int[n];
			for (int j = 0; j < arr.length; j++) {
				arr[j] = sc.nextInt();
			}

			if (Halloumi_Boxes(n, k, arr)) {
				System.out.println("YES");
			} else {
				System.out.println("NO");
			}

		}

	}

	private static boolean Halloumi_Boxes(int n, int k, int[] arr) {
		boolean check = true;
		if (k == 1) {

			for (int i = 1; i < arr.length; i++) {
				if (arr[i] < arr[i - 1]) {
					check = false;
					break;
				}
			}

		} else {
			return true;
		}
		
		return check?true:false;
	}

}

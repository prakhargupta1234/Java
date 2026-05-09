package Contest;

import java.util.Iterator;
import java.util.Scanner;

public class Crazy_Permutations {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			int[] arrA = new int[n];
			int[] arrB = new int[n];
			for (int j = 0; j < arrB.length; j++) {
				arrA[j] = sc.nextInt();
			}
			for (int j = 0; j < arrB.length; j++) {
				arrB[j] = sc.nextInt();
			}

			if (Crazy_Permutations(n, arrA, arrB)) {
				System.out.println("Yes");
			} else {
				System.out.println("No");
			}
		}
	}

	private static boolean Crazy_Permutations(int n, int[] arrA, int[] arrB) {
		boolean ans = true;
		for (int i = 0; i < n - 1; i++) {

			boolean a = arrA[i] <arrA[i + 1];
			boolean b = arrB[i] < arrB[i + 1];

			if (a != b) {
				ans = false;
				break;
			}
		}
		return ans;
	}

}

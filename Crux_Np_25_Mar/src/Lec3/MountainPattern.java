package Lec3;

import java.util.*;

public class MountainPattern {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);

		int n = sc.nextInt();

		int i = 1;
		int space = 2 * n - 3;
		while (i <= n) {
			int j = 1;
			int c = 1;
			while (j <= i) {
				System.out.print(c + "\t");
				j++;
				c++;
			}
			int k = 1;
			while (space <= n) {
				System.out.print("\t");
				space += 2;
			}
			while (j <= i) {
				System.out.print(c + "\t");
				j++;
				c++;
			}
			System.out.println();
			i++;
		}

	}
}
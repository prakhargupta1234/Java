package Lec3;

import java.util.*;

public class PatternRohmbus {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int n = sc.nextInt();
		int star = 1;
		int row = 1;
		int space = n - 1;
		int mirror =1;
		while (row <= 2 * n - 1) {

			int i = 1;
			// space
			while (i <= space) {
				System.out.print("\t");
				i++;
			}

			int j = 1;
			int val = row;
			int p = mirror;

			while (j <= star) {

				System.out.print(+p + "\t");
				/*System.out.print(+val + "\t");*/
				if (j < star / 2 + 1) {
					p++;
				} else {
					p--;
				}
				j++;
			}

			if (row < n) {
				space--;
				star += 2;
				mirror++;
			} else {
				space++;
				star -= 2;
				mirror--;
			}

			System.out.println();
			row++;
		}
	}

}

package Lec3;

public class Pattern16 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int n = 5;
		int space = n-1;
		int star = n;
		int row = 1;

		while (row <= 2 * n - 1) {

			int k = 1;
			while (k <= space) {
				System.out.print("  ");
				k++;
			}
			int j = 1;
			while (j <= star) {
				System.out.print("* ");
				j++;
			}

			// mirror
			if (row < n) {
				space = space - 1;
				star--;
			} else {
				space = space + 1;
				star++;
			}
			System.out.println();
			row++;

		}

	}

}

package Lec2;

public class Pattern21 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 5;
		int star = 1;
		int row = 1;
		int space = 2 * n - 3;
		while (row <= n) {

			int j = 1;
			while (j <= star) {
				System.out.print(" * ");
				j++;
			}

			int i = 1;
			// space
			while (i <= space) {
				System.out.print("   ");
				i++;
			}
			int k = 1;
			if (row == n) {
				k = 2;
			}
			while (k <= star) {

				System.out.print(" * ");
				k++;

			}

			System.out.println();
			space -= 2;
			star++;
			row++;
		}

	}

}

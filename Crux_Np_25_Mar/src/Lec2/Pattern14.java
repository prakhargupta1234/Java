package Lec2;

public class Pattern14 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int n = 5;
		int space = 0;
		int star = 5;
		int row = 1;
		while (row <= n) {
			int j = 1;
			while (j <= space) {
				System.out.print("   ");
				j++;
			}
			int k = 1;
			while (k <= star) {
				System.out.print(" * ");
				k++;
			}
			System.out.println();
			space = space + 2;
			star--;
			row++;

		}

	}

}

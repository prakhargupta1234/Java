package Lec2;

public class Pattern22{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 5;
		int star = n;
		int row = 1;
		int space = -1;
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
			if (row == 1) {
				k = 2;
			}
			while (k <= star) {

				System.out.print(" * ");
				k++;

			}

			System.out.println();
			space +=2;
			star--;
			row++;
		}

	}

}

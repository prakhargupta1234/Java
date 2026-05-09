package Lec3;

public class Pattern15 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int n = 5;
		int space = 0;
		int star = 5;
		int row = 1;
		
		while (row <= 2*n-1) {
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
			// mirror
			if (row < n) {
				space = space + 2;
				star--;
			} else {
				space = space - 2;
				star++;
			}
			System.out.println();
			row++;

		}

	}

}

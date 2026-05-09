package Lec4;

import java.util.Scanner;

public class Invertedhourglass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		    5                   5 
//          5 4               4 5 
//          5 4 3           3 4 5 
//          5 4 3 2       2 3 4 5 
//          5 4 3 2 1   1 2 3 4 5 
//          5 4 3 2 1 0 1 2 3 4 5 
//          5 4 3 2 1   1 2 3 4 5 
//          5 4 3 2       2 3 4 5 
//          5 4 3           3 4 5 
//          5 4               4 5 
//          5                   5 

		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int star = 1;
		int space = 2 * n - 1;
		int i = 1;
		for (i = 1; i <= 2 * n + 1; i++) {

			// star
			int val=n;
			for (int k = 1; k <= star; k++) {
				System.out.print(val+" ");
				val--;
			}
			// space
			for (int l = 1; l <= space; l++) {
				System.out.print("  ");
			}
			int m = 1;
			val++;
			if (i == n + 1) {
				m = 2;
				val++;
			}
			for (; m <= star; m++) {
				System.out.print(val+" ");
				val++;
			}
			// star

			System.out.println();
			if (i <= n) {
				star += 1;
				space -= 2;
			} else {
				star -= 1;
				space += 2;
			}
		}

	}

}

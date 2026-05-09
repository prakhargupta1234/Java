package Lec4;

import java.util.Scanner;

public class PatternDoublesidedarrow {

	public static void main(String[] args) {

//      	  1 
//        2 1   1 2 
//    3 2 1       1 2 3 
//4 3 2 1           1 2 3 4 
//    3 2 1       1 2 3 
//        2 1   1 2 
//            1 
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int space = n - 1;
		int star = 1;
		int space1 = -1;
		int val=1;
		for (int i = 1; i <= n; i++) {
			// space
			for (int j = 1; j <= space; j++) {
				System.out.print("  ");
			}

			// star
			int c= star;
			for (int k = 1; k <= star; k++) {
				System.out.print(c+" ");
				c--;
			}
			// space
			for (int j = 1; j <= space1; j++) {

				System.out.print("  ");
			}
			// star
			if (space1 >= 0) {
				int v=1;
				for (int k = 1; k <= star; k++) {
					
					System.out.print(v+" ");
					v++;
				}
			}

			if (i < n / 2 + 1) {
				space -= 2;
				star += 1;
				space1 += 2;val++;
			} else {
				space += 2;
				star -= 1;
				space1 -= 2;
				val--;
			}
			System.out.println();
		}
 //		space-=1;
 //		star+=1;
 //		space1+=1;

	}

}

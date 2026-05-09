package Lec3;

import java.util.*;

public class HollowRohmbus {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
	
		int i = 1;
		while (i <= n) {
			int k = 1;
			while (k <= n-i) {
				System.out.print("   ");
				k++;
			}

			int j = 1;
			while (j <= n) {
				if (i == 1 || i == n || j == 1 || j == n) {
					System.out.print(" * ");

				} else {
					System.out.print("   ");
				}
				j++;
			}
			System.out.println();

			i++;

		}

	}

}








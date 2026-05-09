package Context;

import java.util.Scanner;

public class Social_Experiment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			if (n == 2) {
				System.out.println(2);
			} else if (n == 3) {
				System.out.println(3);
			} else if (n % 2 == 0) {
				System.out.println(0);
			} else {
				System.out.println(1);
			}
		}
	}

}

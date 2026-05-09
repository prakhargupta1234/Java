package Solve;

import java.util.Scanner;

public class Division {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			if (n <= 1399) {
				System.out.println("Division 4");
			} else if (n >= 1400 && n < 1600) {
				System.out.println("Division 3");
			} else if (n >= 1600 && n <= 1899) {
				System.out.println("Division 2");
			} else if (n >= 1900) {

				System.out.println("Division 1");
			}
		}
	}

}

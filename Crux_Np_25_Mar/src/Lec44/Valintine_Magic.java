package Lec44;

import java.util.Arrays;
import java.util.Scanner;

public class Valintine_Magic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int m = sc.nextInt();
		int[] boys = new int[n];
		int[] girls = new int[m];
		for (int i = 0; i < boys.length; i++) {
			boys[i] = sc.nextInt();
		}
		for (int i = 0; i < girls.length; i++) {
			girls[i] = sc.nextInt();
		}
		Arrays.sort(boys);
		Arrays.sort(girls);
		System.out.println(Valintine(boys, girls, 0, 0));
	}

	public static int Valintine(int[] boys, int[] girls, int i, int j) {
		if (i == boys.length) {
			return 0;
		}

		if (j == girls.length) {
			return 999999;
		}

		int sel = Math.abs(boys[i] - girls[j]) + Valintine(boys, girls, i + 1, j + 1);
		int rej = Valintine(boys, girls, i, j + 1);
		return Math.min(sel, rej);
	}

}

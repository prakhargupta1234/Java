package Solve;

import java.util.Scanner;

public class Candies_and_Two_Sisters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			System.out.println(Candies_and_Two_Sisters(n));
		}
	}

	private static int  Candies_and_Two_Sisters(int n) {
		
		int ans = (n-1)/2;
		return ans;
	}

}

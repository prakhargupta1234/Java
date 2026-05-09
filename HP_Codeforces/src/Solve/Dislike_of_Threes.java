package Solve;

import java.util.Scanner;

public class Dislike_of_Threes {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int k= sc.nextInt();
			int ans= 0;
			int val=1;
			for (int j = 0; j <k;) {
				if(val%3==0|| val%10==3) {
					val++;
					continue;
				}
				val++;
				j++;
			}
			System.out.println(val-1);
		}

	}

}

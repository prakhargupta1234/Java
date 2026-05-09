package Solve;

import java.util.Scanner;

public class Required_Remainder {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int x= sc.nextInt();
			int y= sc.nextInt();
			int n= sc.nextInt();
			
			System.out.println(Required_Remainder(x, y , n));
		}

	}

	private static int  Required_Remainder(int x, int y, int n) {
		
		int k= (n- (n-y)%x);
		return k;
	}

}

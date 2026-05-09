package Solve;

import java.util.Scanner;

public class Balanced_Array {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			if(n%4!=0) {
				System.out.println("NO");
				continue;
			}else {
				System.out.println("YES");
				
				int c=n/2;
				int even=0;
				int odd=0;
				for (int j = 1; j <= c; j++) {
	                int val = 2 * j;
	                System.out.print(val + " ");
	                even += val;
	            }
				
				for (int j = 1;  j< c; j++) {
	                System.out.print((2 * j - 1) + " ");
	                odd+= (2 * j - 1);
	            }

				System.out.println(even-odd);
			}
		}

	}

}

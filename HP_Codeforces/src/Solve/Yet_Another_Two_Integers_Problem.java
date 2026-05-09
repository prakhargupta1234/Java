package Solve;

import java.util.Scanner;

public class Yet_Another_Two_Integers_Problem {

	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i <t; i++) {
			int a= sc.nextInt();
			int b= sc.nextInt();
			if(a==b) {
				System.out.println(0);
				continue;
			}
			int ans= Math.abs(a-b);
			int mod= ans%10;
			int div= ans/10;
			if(mod>0) {
				div++;
			}
			
			System.out.println(div);
		}

	}

}

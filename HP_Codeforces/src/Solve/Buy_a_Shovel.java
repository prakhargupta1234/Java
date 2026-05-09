package Solve;

import java.util.Scanner;

public class Buy_a_Shovel {

	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		int k= sc.nextInt();
		int r= sc.nextInt();
		
		
		for(int i=1;i<=9;i++) {
			if((i*k)%10==r|| (i*k)%10==0) {
				System.out.println(i);
				break;
			}
		}
	}
}

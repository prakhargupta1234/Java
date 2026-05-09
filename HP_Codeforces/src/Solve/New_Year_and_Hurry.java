package Solve;

import java.util.Scanner;

public class New_Year_and_Hurry {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int n = sc.nextInt();
		int k= sc.nextInt();
		int rest = 240-k;
		int c=0;
		int inc=1;
		while(c+(inc*5)<=rest&&n>0) {
			n--;
			c= c+(inc*5);
			inc++;
		}
		System.out.println(inc-1);
	}

}

package Solve;

import java.util.Scanner;

public class Insomnia_cure {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int k= sc.nextInt();
		int l= sc.nextInt();
		int m= sc.nextInt();
		int n= sc.nextInt();
		int d= sc.nextInt();
		int ans=0;
		for (int i = 1; i <=d; i++) {
			if (i%k==0|| i%l==0||i%m==0|| i%n==0) {
				ans++;
			}
		}
		
		System.out.println(ans);
	}
	

}

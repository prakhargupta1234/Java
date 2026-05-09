package Solve;

import java.util.Scanner;

public class Mishka_and_Game {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int t = sc.nextInt();
		int c=0;
		int m =0;
		for (int i = 0; i < t; i++) {
			
			int a= sc.nextInt();
			int b = sc.nextInt();
			if (a > b) {
			    m++;      
			} else if (a < b) {
			    c++;      
			}
		}
		if(c>m) {
			System.out.println("Chris");
		}else if(m>c){
			System.out.println("Mishka");
		}else {
				System.out.println("Friendship is magic!^^");
		}

	}

}

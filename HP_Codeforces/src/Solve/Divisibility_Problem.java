package Solve;

import java.util.Scanner;

public class Divisibility_Problem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int t= sc.nextInt();
		for (int i = 0; i < t; i++) {
			int a= sc.nextInt();
			int b= sc.nextInt();
			int c=a%b;
			//13 9
			if(c==0) {
				System.out.println(0);
			}else {
			System.out.println(b-c);
			}
			
		}

	}

}

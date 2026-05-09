package Lec4;

import java.util.Scanner;

public class Patternfebseries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int s=0;
		int b =1;
		
		
		for (int i = 0; i < n; i++) {
			for (int j = 0; j <=i; j++) {
				System.out.print(s+"\t");
				
				int c = s+b;
				s=b;
				b=c;
				
				
			}
			System.out.println();
			
		}
		
	}

}



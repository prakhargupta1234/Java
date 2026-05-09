package Solve;

import java.util.Scanner;

public class Lucky {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int t= sc.nextInt();
		for(int i=0;i<t;i++) {
			String s= sc.next();
			int sum1= 0;
			int sum2=0;
			for (int j = 0; j < 3; j++) {
				sum1 = sum1+(s.charAt(j)-'0');
			}
			for (int j = 3; j < 6; j++) {
				sum2 = sum2+(s.charAt(j)-'0');
			}
			if(sum1== sum2) {
				System.out.println("Yes");
			}else {
				System.out.println("No");
			}
		}

	}

}

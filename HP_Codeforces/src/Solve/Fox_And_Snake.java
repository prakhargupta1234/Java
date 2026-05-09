package Solve;

import java.util.Scanner;

public class Fox_And_Snake {

	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		int n = sc.nextInt();
		int m= sc.nextInt();
		boolean toggle=true;
		for(int i=1;i<=n;i++) {
			if(i%2!=0) {
				for(int j=0;j<m;j++) {
					System.out.print("#");
				}
				System.out.println();
			}else {
				if(toggle) {
					for(int j=1;j<m;j++) {
						System.out.print(".");
					}
					System.out.print("#");
					System.out.println();
				}else {
					System.out.print("#");
					for(int j=1;j<m;j++) {
						System.out.print(".");
					}
					System.out.println();
				}
				toggle= !toggle;
			}
			
		}
	}

}

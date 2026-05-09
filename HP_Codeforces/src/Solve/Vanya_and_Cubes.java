package Solve;

import java.util.Scanner;

public class Vanya_and_Cubes {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int n = sc.nextInt();
		int h=1;
		int u=0;
		while(u+(h*(h+1)/2)<= n) {
			u= u+(h*(h+1)/2);
			h++;
			
		}
		System.out.println(h-1);
		

	}

}

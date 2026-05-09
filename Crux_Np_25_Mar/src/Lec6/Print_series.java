package Lec6;

import java.util.Scanner;

public class Print_series {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n1= sc.nextInt();
		int n2= sc.nextInt();
		print_series(n1,n2);

	}
	public static void print_series(int n1, int n2)
	{
		int counter =0;
		for (int i = 1; i <= n1+counter; i++) {
			int num = 3*i+2;
			if(num%n2==0) 
			{
				counter++;
			}
			else {
				System.out.println(num);
			}
		}
	}

}

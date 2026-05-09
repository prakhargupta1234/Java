package Contest;

import java.util.Scanner;

public class Maple_and_Multiplication {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int t= sc.nextInt();
		for (int i = 0; i < t; i++) {
			int a= sc.nextInt();
			int b= sc.nextInt();
			
			
			System.out.println(Maple_and_Multiplication(a,b));
		}
	}

	private static int  Maple_and_Multiplication(int a, int b) {
		
		int x= lcm(a,b);
		//System.out.println(x);
		int c=0;
		if (a!=x) {
			c++;
		}
		if (b!=x) {
			c++;
		}
		
		return c;
	}

	private static int lcm(int a, int b) {
		
		int n1=a;
		int n2=b;
		while (a>0&&b>0) {
			if (a>b) {
				a= a%b;
			}else {
				b= b%a;
			}
		}
		int hcf=0;
		if (a>0) {
			hcf= a;
		}
		else{
			hcf= b;
		}
		int lcm= (n1*n2)/hcf;
		return lcm;
	}

}

package Question;

import java.util.Scanner;

public class Beautiful_Year {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int x = n;

		while (true) {
			x++;
			int a = x / 1000;
			int b= (x/100)%10;
			int c= (x/10)%10;
			int d= x%10;
			
			if (a!=b&& b!=c&& a!=c&& a!=d&&b!=d&&c!=d) {
				System.out.println(x);
				break;
			}
		}

	}

}

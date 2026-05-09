package Contest;

import java.awt.List;
import java.util.Scanner;

public class Divisible_Duel {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int t= sc.nextInt();
		for (int i = 0; i <t; i++) {
			int x= sc.nextInt();
			int y= sc.nextInt();
			if (Divisible_Duel(x, y)) {
				System.out.println("YES");
			}else {
				System.out.println("NO");
			}
		}
	}

	private static boolean Divisible_Duel(int x, int y) {
		int even=0;
		int odd=0;
		int c=1;
		while(x*c<=y) {
			int n= x*c;
			if (n%2==0) {
				//System.out.println(n);
				even= even+n;
			}else {
				odd= odd+n;
				//System.out.println(n);
			}
			c++;
		}
		
		return even>=odd;
	}

}

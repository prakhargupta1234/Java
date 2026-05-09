package Contest;

import java.util.Scanner;

public class Drawing_Chances {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt(); //total match
			int m= sc.nextInt();  //played match
			String s= sc.next();
			
			if (isitpossible(n,m,s)) {
				System.out.println("Yes");
			}else {
				System.out.println("No");
			}
		}
	}

	private static boolean isitpossible(int n, int m, String s) {
		// TODO Auto-generated method stub
		int a=0;
		int b=0;
		for (int i = 0; i <s.length(); i++) {
			char ch= s.charAt(i);
			if (ch=='1') {
				a++;
			}else {
				b++;
			}
		}
		
		int diff= Math.abs(a-b);
		int rem= n-m;
		boolean c1= false;
		boolean c2= false;
		if (diff<=rem) {
			c1= true;
		}
		
		if ((rem-diff)%2==0) {
			c2= true;
		}
		return c1&&c2;
	}

}

package Contest;

import java.util.Scanner;

public class Binary_Flip {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			String s= sc.next();
			System.out.println(Binary_Flip(s, n));
		}

	}

	private static int  Binary_Flip(String s, int n) {
		
		int c00=0;
		int c11= 0;
		for (int i = 0; i < n-1; i++) {
			if (s.charAt(i)=='0'&& s.charAt(i+1)=='0') {
				c00++;
			}
			if (s.charAt(i)=='1'&& s.charAt(i+1)=='1') {
				c11++;
			}
		}
		
		if (c11>=c00) {
			return 0;
		}
		
		int req= c00- c11;
		return( req+1)/2;
	}

}

package Contest;

import java.util.Iterator;
import java.util.Scanner;

public class Shift_Sort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n= sc.nextInt();
			String s= sc.next();
			
			System.out.println(Shift_Sort(n,s));
		}
	}

	private static int Shift_Sort(int n, String s) {
		int ans=0;
		int zero=0;
		for (int i = 0; i < n; i++) {
			if (s.charAt(i)=='0') {
				zero++;
			}
		}
		
		for (int i = 0; i <zero; i++) {
			if (s.charAt(i)=='1') {
				ans++;
			}
		}
		return ans;
	}

}

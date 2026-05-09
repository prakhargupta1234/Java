package Solve;

import java.util.Scanner;

public class Square_String {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int t= sc.nextInt();
		for (int i = 0; i <t; i++) {
			String s= sc.next();
			if (Square_String(s)) {
				System.out.println("YES");
			}else {
				System.out.println("NO");
			}
			
		}

	}
	public static boolean Square_String(String s) {
		if(s.length()%2!=0) {
			return false;
		}
		int n = s.length();
		int j= 0;
		int k= n/2;
		for (int l = 0; l < n/2; l++) {
			if(s.charAt(j)!= s.charAt(k)) {
				return false;
			}
			j++;
			k++;
		}
		return true;
		
	}

}

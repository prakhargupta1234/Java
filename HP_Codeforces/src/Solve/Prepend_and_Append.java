package Solve;

import java.util.Scanner;

public class Prepend_and_Append {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int t= sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			String s= sc.next();
			System.out.println(Prepend_and_Append(n, s));
		}

	}

	private static int Prepend_and_Append(int n, String s) {
		int i=0;
		int j= n-1;
		while(i<j) {
			if(s.charAt(i)== s.charAt(j)) {
				break;
			}
			i++;
			j--;
		}
		
		return j-i+1;
	}

}

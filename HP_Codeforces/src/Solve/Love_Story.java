package Solve;

import java.util.Scanner;

public class Love_Story {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int n= sc.nextInt();
		for (int i = 0; i < n; i++) {
			
			String s= sc.next();
			String m= "codeforces";
			int c=0;
			for(int j=0;j<s.length();j++) {
				if(s.charAt(j)!= m.charAt(j)) {
					c++;
				}
			}
			System.out.println(c);
		}

	}

}

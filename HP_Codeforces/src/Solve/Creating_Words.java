package Solve;

import java.util.Scanner;

public class Creating_Words {

	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		int t= sc.nextInt();
		for (int i = 0; i < t; i++) {
			String s1= sc.next();
			String s2= sc.next();
			
			char[] ch1= s1.toCharArray();
			char [] ch2= s2.toCharArray();
			char ch= ch1[0];
			ch1[0]= ch2[0];
			ch2[0]= ch;
			System.out.println(new String(ch1)+" "+new String(ch2));
			
		}

	}

}

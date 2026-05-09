package Solve;

import java.util.Iterator;
import java.util.Scanner;

public class Vlad_and_Best_of_Five {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			String s= sc.next();
			
			int a=0;
			int b=0;
			for (int j = 0; j < s.length(); j++) {
				char ch = s.charAt(j);
				if(ch=='A') {
					a++;
				}else {
					b++;
				}
			}
			if(a>b) {
				System.out.println("A");
			}else {
				System.out.println("B");
			}
		}

	}

}

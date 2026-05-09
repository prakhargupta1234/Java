package Solve;

import java.util.Scanner;

public class Borze {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		String s= sc.next();
		String ans="";
		for (int i = 0; i <s.length(); i++) {
			char ch= s.charAt(i);
			if(ch== '.') {
				ans= ans+'0';
			}else if(ch=='-') {
				if(s.charAt(i+1)=='.') {
					ans= ans+'1';
					i++;
				}else if(s.charAt(i+1)=='-') {
					ans= ans+'2';
					i++;
				}
			}
		}
		System.out.println(ans);

	}

}

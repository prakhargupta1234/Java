package Solve;

import java.util.Scanner;

public class Ultra_Fast_Mathematician {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		String s1= sc.next();
		String s2= sc.next();
		StringBuilder sb= new StringBuilder();
		for(int i=0;i<s1.length();i++) {
			if(s1.charAt(i)==s2.charAt(i)) {
				sb.append('0');
			}else {
				sb.append('1');
			}
		}
		System.out.println(sb.toString());
	}

}

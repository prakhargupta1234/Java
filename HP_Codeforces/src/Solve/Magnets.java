package Solve;

import java.util.Scanner;

public class Magnets {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int n  = sc.nextInt();
		int c=0;
		String curr="";
		String prev="";
		for(int i=0;i<n;i++) {
			curr= sc.next();
			if(prev.length()==0|| prev.charAt(1)== curr.charAt(0)) {
				c++;
			}
			prev= curr;
		}
		System.out.println(c);
	}

}

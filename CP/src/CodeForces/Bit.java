package CodeForces;

import java.util.Scanner;

public class Bit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int n = sc.nextInt();
		int c=0;
		for(int i=0;i<n;i++) {
			String s= sc.next();
			if(s.equals("X++")||s.equals("++X")) {
				c++;
			} else {
				c--;
			}
		}
		System.out.println(c);
	}

}

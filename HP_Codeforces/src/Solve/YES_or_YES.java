package Solve;

import java.util.Iterator;
import java.util.Scanner;

public class YES_or_YES {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int t= sc.nextInt();
		for(int i=0;i<t;i++) {
			String s= sc.next();
			if (YES_or_YES(s)) {
				System.out.println("YES");
			}else {
				System.out.println("NO");
			}
		}
	}

	private static boolean YES_or_YES(String s) {
		
		
		if (s.length()>3) {
			return false;
		}


		if(s.charAt(0)!= 'y'&&s.charAt(0)!='Y') {
			return false;
		}
		
		if(s.charAt(1)!= 'e'&&s.charAt(1)!='E') {
			return false;
		}
		
		if(s.charAt(2)!= 's'&&s.charAt(2)!='S') {
			return false;
		}
		
		return true;
		
		
	}

}

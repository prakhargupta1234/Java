package Contest;

import java.util.Scanner;

public class Tactical_Conversion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int t =sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			String s= sc.next();
			if (Tactical_Conversion(n,s)) {
				System.out.println("YES");
			}else {
				System.out.println("NO");
			}
			
		}
	}

	private static boolean Tactical_Conversion(int n, String s) {
		 int f1 = -1;
	     int l1 = -1;
	     int c=0;   
	        for (int i = 0; i < n; i++) {
	        	if (s.charAt(i)=='1') {
	        		if (f1==-1) {
						f1=i;
					}
	        		l1=i;
	        		c++;
				}   
	        }

	       boolean ans= (c==2||c==3)&& (l1-f1+1==c);
	       
	       
	       if (ans) {
			return false;
	       }
	       
	       return true;
	}

}

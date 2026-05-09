package Contest;

import java.util.Scanner;

public class Signal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int t= sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n= sc.nextInt();
			String s= sc.next();
			int idx=-1;
			for (int j = 0; j < n; j++) {
				if(s.charAt(j)=='0') {
					idx=i;
					break;
				}
			}
			 int c = 0;
	            if (idx != -1) {
	                for (int j = idx + 1; j < n; j++) {
	                    if (s.charAt(j) == '1') {
	                        c++;
	                    }
	                }
	            }

	            System.out.println(c);
		}		
	}

}

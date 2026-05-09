package StringAssignment;

import java.util.Scanner;

public class StringsStringCompression {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		String  s= sc.next();
		String ans="";
		int c=1;
		ans= String.valueOf(s.charAt(0));
		for (int i = 0; i <s.length()-1; i++) {
			if (s.charAt(i)!= s.charAt(i+1)) {
				if (c>1) {
					ans= ans+c+s.charAt(i+1);
					
				}else {
					ans= ans+s.charAt(i+1);
				}
				c=1;
			}else {
				c++;
			}
		}
		if (c>1) {
			ans= ans+c;
		}
		
		System.out.println(ans);
		
	}

}

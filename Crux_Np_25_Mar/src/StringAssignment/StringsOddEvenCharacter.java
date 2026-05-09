package StringAssignment;

import java.util.Scanner;

public class StringsOddEvenCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		String s= sc.next();
		
		String ans="";
		
		for (int i = 0; i <s.length(); i++) {
			if (i%2==0) {
				char ch= (char) (s.charAt(i)+1);
				//int idx= ch-'a';
				ans= ans+ (ch);
			}else {
				char ch= (char) (s.charAt(i)-1);
				ans= ans+ (ch);	
			}
		}
		
		System.out.println(ans);
	}

}

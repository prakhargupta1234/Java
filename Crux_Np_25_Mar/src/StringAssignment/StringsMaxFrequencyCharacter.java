package StringAssignment;

import java.util.Scanner;

public class StringsMaxFrequencyCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String s= sc.next();
		
		int [] freq= new int[128];
		for (int i = 0; i < s.length(); i++) {
			int idx= (int)s.charAt(i);
			freq[idx]++;
		}
		
		int max= 0;
		char ch= s.charAt(0);
		for (int i = 0; i < freq.length; i++) {
			if (freq[i]!=0) {
				if (max<freq[i]) {
					max= freq[i];
					ch = (char)i;
				}
			}
		}
		System.out.println( ch);
	}

}

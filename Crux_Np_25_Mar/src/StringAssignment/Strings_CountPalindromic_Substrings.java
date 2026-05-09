package StringAssignment;

import java.util.Scanner;

public class Strings_CountPalindromic_Substrings {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String s = sc.next();
		System.out.println(Is_Palindromic(s));

	}

	public static int Is_Palindromic(String s) {

		int odd = 0;
		int even = 0;

		for (int axis = 0; axis < s.length(); axis++) {
			for (int orbit = 0; axis - orbit >= 0 && axis + orbit < s.length(); orbit++) {
				if (s.charAt(axis-orbit)!= s.charAt(axis + orbit)) {
					break;
				}
				odd++;
			}
		}
		
		
		for (double axis = 0.5; axis < s.length(); axis++) {
			for (double orbit = 0.5; axis - orbit >= 0 && axis + orbit < s.length(); orbit++) {
				if (s.charAt((int)(axis-orbit))!= s.charAt((int)(axis+orbit))) {
					break;
				}
				even++;
			}
		}
		
		return odd+even;
	}

}

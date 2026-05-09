package Solve;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;


public class Anton_and_Letters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		String s= sc.nextLine();
		if (s.length()<3) {
			System.out.println(0);
			return;
		}
		s=s.substring(1, s.length()-1);
		Set<Character> set= new HashSet<Character>();
		for(char ch: s.toCharArray()) {
			if (ch >= 'a' && ch <= 'z'){
				set.add(ch);
			}
		}
		System.out.println(set.size());
	}

}

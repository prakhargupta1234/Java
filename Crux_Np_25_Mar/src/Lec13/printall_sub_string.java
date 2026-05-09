package Lec13;

import java.util.Iterator;

public class printall_sub_string {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "Coding";
		
		for (int i = 0; i < s.length(); i++) {
			for (int j = i+1; j <= s.length(); j++) {
			  //System.out.println(s.subSequence(i, j));
				System.out.println(s.substring(i, j));
			}
			System.out.println();
			
		}
	}

}

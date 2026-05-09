package Recursion_Assignment;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Recursion_Keypad_Codes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		String s= sc.next();
		String ans="";
		Letter_Combination(s,ans);
		for (int i = 0; i < ll.size(); i++) {
			System.out.print(ll.get(i)+" ");
		}
		System.out.println();
		System.out.println(ll.size());
		
	}
	static List< String> ll = new ArrayList<String>();
	private static void Letter_Combination(String ques, String ans) {
		
		if (ques.length()==0) {
			ll.add(ans);
			return;
		}
		
		char ch = ques.charAt(0);
		String press= keys[ch-'0'];
		for (int i = 0; i < press.length(); i++) {
			Letter_Combination(ques.substring(1), ans+press.charAt(i));
		}
	}
	// 1 -> abc , 2 -> def , 3 -> ghi , 4 -> jkl , 5 -> mno , 6 -> pqrs , 7 -> tuv , 8 -> wx , 9 -> yz
	static String[] keys= {"","abc","def","ghi", "jkl", "mno","pqrs","tuv", "wx", "yz"};

}

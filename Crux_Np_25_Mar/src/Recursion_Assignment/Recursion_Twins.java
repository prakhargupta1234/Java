package Recursion_Assignment;

import java.util.Scanner;

public class Recursion_Twins {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		String s= sc.next();
		System.out.println(Recursion_Twins(s));
	}

	private static int Recursion_Twins(String s) {
		if (s.length()<3) {
			return 0;
		}else if (s.charAt(0)== s.charAt(2)) {
			return 1+Recursion_Twins(s.substring(1));
		}else {
			return Recursion_Twins(s.substring(1));
		}
	}

}

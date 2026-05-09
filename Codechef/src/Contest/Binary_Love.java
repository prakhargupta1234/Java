package Contest;

import java.util.Scanner;



public class Binary_Love {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int  t= sc.nextInt();
		for (int i = 0; i <t; i++) {
			int n = sc.nextInt();
			String s= sc.next();
			System.out.println(Binary_Love(n,s));
		}
	}

	private static String Binary_Love(int n, String s) {
		boolean oz= s.contains("10");
		boolean zo= s.contains("01");
		if (oz&&zo) {
			return "Alice";
		}else if (oz==false||zo==false) {
			return "Bob";
		}else {
			return "Alice";
		}
	}

}

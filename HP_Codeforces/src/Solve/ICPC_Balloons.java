package Solve;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class ICPC_Balloons {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n= sc.nextInt();
			String s= sc.next();
			System.out.println(ICPC_Balloons(n,s));
		}

	}

	private static int  ICPC_Balloons(int n, String s) {
		int ans= n;
		Set<Character> set= new HashSet<Character>();
		for(char ch: s.toCharArray()) {
			set.add(ch);
		}
		return ans+set.size();
	}

}

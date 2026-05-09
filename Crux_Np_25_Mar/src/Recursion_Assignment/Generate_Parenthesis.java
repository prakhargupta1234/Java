package Recursion_Assignment;

import java.util.Scanner;

public class Generate_Parenthesis {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		String ans = "";
		Generate_Parenthesis(n, 0, 0, "");
	}

	public static void Generate_Parenthesis(int n,int open, int close,String ans) {
		
		if (open==n&& close==n) {
			System.out.println(ans);
			return;
		}
		
		if (open>n || close>open) {
			return;
		}
		
	
		Generate_Parenthesis(n,open,close+1, ans+")");
		Generate_Parenthesis(n, open+1, close, ans+"(");
		
		
	}

}

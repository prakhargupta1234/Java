package Recurssion;

import java.util.ArrayList;
import java.util.*;
import java.util.List;

public class Permutation_Sequence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 4;
		int k = 9;
		System.out.println(Permutation_Sequence(n, k));

	}

	public static String Permutation_Sequence(int n, int k) {
		String ques = "";
		for (int i = 1; i <= n; i++) {
			ques = ques + i;
		}
		ll= new ArrayList<String>();
		targetK=k;
		answer= null;
		Print(ques, "");
		
		return answer;
	}

	static List<String> ll;
	static int targetK;
	static String answer;

	public static void Print(String ques, String ans) {
		if (answer!= null) {
			return;
		}
		if (ques.length() == 0) {
			ll.add(ans);
			 if (ll.size() == targetK) {
	                answer = ans; 
	            }
			return;
		}

		for (int i = 0; i < ques.length(); i++) {
			if (answer!= null) {
				return;
			}
			char ch = ques.charAt(i);
			String s1 = ques.substring(0, i);
			String s2 = ques.substring(i + 1);
			Print(s1 + s2, ans + ch);
		}
	}

}

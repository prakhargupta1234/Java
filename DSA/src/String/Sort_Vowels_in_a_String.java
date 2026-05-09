package String;

import java.util.PriorityQueue;

public class Sort_Vowels_in_a_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "lYmpH";
		System.out.println(Sort_Vowels_in_a_String(s));
	}

	public static String Sort_Vowels_in_a_String(String s) {
		PriorityQueue<Integer> pq= new PriorityQueue<Integer>();
		char[] arr= s.toCharArray();
		for (int i = 0; i < arr.length; i++) {
			if (isvowel(arr[i])) {
				pq.add((int)arr[i]);
				arr[i]='0';
			}
		}
		String ans="";
		for (int i = 0; i < arr.length; i++) {
			char ch= arr[i];
			if (ch=='0') {
				int n= pq.poll();
				ch= (char)n;
				ans= ans+ch;
			}else {
				ans= ans+ch;
			}
		}
		return ans;
	}
	
	public static boolean isvowel(char ch) {
		if (ch=='a'|| ch=='A') {
			return true;
		}else if (ch=='e'|| ch=='E') {
			return true;
		}
		
		else if (ch=='i'|| ch=='I') {
			return true;
		}
		else if (ch=='O'|| ch=='o') {
			return true;
		}
		else if (ch=='u'|| ch=='U') {
			return true;
		}else {
			return false;
		}
	}
}

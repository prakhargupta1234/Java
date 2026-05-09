package Lec25;

import java.util.Stack;

public class ConstructSmallestNumberFromDIString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s= "IIIDIDDD";
		System.out.println(ConstructSmallestNumber(s));
		
	}

	public static String ConstructSmallestNumber(String s) {
	
		int []ans=new int[s.length()+1];
		Stack<Integer> st= new Stack<Integer>();
		int c=1;
		for (int i = 0; i <= s.length(); i++) {
			if (i==s.length() || s.charAt(i)=='I') {
				ans[i]=c++;
				while (!st.isEmpty()) {
					ans[st.pop()]=c++;
					
				}
			}else {
				st.push(i);
			}
		}
		
		String str= "";
		for (int v : ans) {
			str= str+v;
		}
		return str;
	}

}

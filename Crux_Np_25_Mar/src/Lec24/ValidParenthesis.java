package Lec24;

import java.security.Identity;
import java.util.Stack;

public class ValidParenthesis {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s= "()[]{}";
		System.out.println(isValid(s));
		
	}
	public static boolean isValid(String s) {
		Stack<Character> st= new Stack<>();
		
		for (int i = 0; i <s.length(); i++) {
			
			char ch = s.charAt(i);
			if (ch=='{'||ch=='['||ch=='(') {
				st.push(ch);
			}
			else 
			{
				if (st.isEmpty()) {
					return false;
				}else if (ch=='}'&& st.peek()!='{') {
					return false;
				}
				else if (ch==']'&& st.peek()!='[') {
					return false;
				}
				else if (ch==')'&& st.peek()!='(') {
					return false;
				}
				
				st.pop();
				
			}
		}
		
		return st.isEmpty();
	}
	

}

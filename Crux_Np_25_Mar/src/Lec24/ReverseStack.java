package Lec24;

import java.util.Stack;

import Lec4.reverse_digit;

public class ReverseStack {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Stack<Integer> st =new Stack<Integer>();
		st.push(10);
		st.push(20);
		st.push(30);
		st.push(40);
		st.push(50);
		st.push(60);
		st.push(70);
		System.out.println(st);
		Reverse(st);
		System.out.println( st);
	}
	public static void Reverse(Stack<Integer> st  ) {
		if (st.isEmpty()) {
			return;
		}
		
		int x= st.pop();
		Reverse(st);
		AddLast(st, x);
	}
	public static void AddLast(Stack<Integer> st , int item) {
		if (st.empty()) {
			st.push(item);
			return;
		}
		
		int x= st.pop();
		AddLast(st, item);
		st.push(x);
	}

}

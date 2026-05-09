package Lec24;

import java.util.Stack;

public class AddLastInStack {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Stack<Integer> st= new java.util.Stack<>();
		
		st.push(10);
		st.push(20);
		st.push(30);
		st.push(40);
		st.push(50);
		st.push(60);
		st.push(70);
		System.out.println(st);
		AddLast(st, 7);
		System.out.println( st);
		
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

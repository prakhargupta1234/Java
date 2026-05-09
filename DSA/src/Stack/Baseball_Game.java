package Stack;

import java.util.Stack;

public class Baseball_Game {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String[] arr = { "5","-2","4","C","D","9","+","+" };
		System.out.println(Baseball_Game(arr));
	}

	public static int Baseball_Game(String[] arr) {
		Stack<Integer> st = new Stack<Integer>();
		for (int i = 0; i < arr.length; i++) {
			if ( arr[i].equals("+")) {
				int r1 = st.pop();
				int r2 = st.pop();

				st.push(r2);
				st.push(r1);
				st.push(r1 + r2);
			} else if (arr[i].equals("C")) {
				st.pop();
			} else if (arr[i].equals("D")) {
				int x = st.peek();
				st.push(x * 2);
			} else {
				//int x =;
				st.push( Integer.parseInt(arr[i]));
			}
		}
	
		int sum = 0;
		while (!st.isEmpty()) {
			sum = sum + st.pop();
			//st.pop();
		} 
		return sum;
	}
}

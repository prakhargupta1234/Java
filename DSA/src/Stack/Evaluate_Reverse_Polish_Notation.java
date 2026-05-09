package Stack;

import java.util.Stack;

public class Evaluate_Reverse_Polish_Notation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String[] arr = { "4", "13", "5", "/", "+" };
		System.out.println(Evaluate_Reverse_Polish_Notation(arr));
	}

	public static int Evaluate_Reverse_Polish_Notation(String[] arr) {
		Stack<Integer> st = new Stack<Integer>();
		int ans = 0;
		for (int i = 0; i < arr.length; i++) {
			String s= arr[i];
			if (s.equals("+")) {
				int x1 = st.pop();
				int x2 = st.pop();
				int val = x2 + x1;
				st.push(val);

			} else if (s.equals("-")) {
				int x1 = st.pop();
				int x2 = st.pop();
				int val = x2 - x1;
				st.push(val);
			} else if (s.equals("*")) {

				int x1 = st.pop();
				int x2 = st.pop();
				int val = x2 * x1;
				st.push(val);
			} else if (s.equals("/")) {
				int x1 = st.pop();
				int x2 = st.pop();
				int val = x2 / x1;
				st.push(val);
			} else {
				st.push(Integer.parseInt(s));
			}
		}
		return st.pop();
	}

}

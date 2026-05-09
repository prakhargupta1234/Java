package Lec17;

import java.util.ArrayList;
import java.util.List;

public class leetcode17 {
	static String[] key = { "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz" };

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String ques = "239";
		 List<String> li = new ArrayList<>();
		 leetcode17(ques, "",li);
		 System.out.println(li);

	}

	public static void leetcode17(String ques, String ans, List<String> li) {
		if (ques.length() == 0) {
			// System.out.println(ans);
			li.add(ans);
			return;
		}
		char ch = ques.charAt(0);
		String press = key[ch - '0'];
		for (int i = 0; i < press.length(); i++) {
			leetcode17(ques.substring(1), ans + press.charAt(i), li);

		}
	}

}

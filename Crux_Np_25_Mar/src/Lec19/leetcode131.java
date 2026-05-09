package Lec19;

import java.util.ArrayList;
import java.util.List;

public class leetcode131 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "nitin";
		List<String> li = new ArrayList<String>();
		List<List<String>> ans = new ArrayList<>();
		Partition(s, "", li, ans);
		System.out.println(ans);
	}

	public static void Partition(String ques, String ans,List<String> li,List<List<String>> ans1) {
		// TODO Auto-generated method stub
		if (ques.length() == 0) {
			//System.out.println(li);
			ans1.add(new ArrayList<String>(li));
			return;

		}
		for (int cut = 1; cut <= ques.length(); cut++) {
			String s = ques.substring(0, cut);
			if (isPalindrom(s)) {
				li.add(s);
				Partition(ques.substring(cut), ans + s + "|",li,ans1);
				li.remove(li.size()-1);
			}

		}
	}

	public static boolean isPalindrom(String s) {
		int i = 0;
		int j = s.length() - 1;
		while (i < j) {
			if (s.charAt(i) != s.charAt(j)) {
				return false;
			}
			i++;
			j--;
		}
		return true;

	}
}

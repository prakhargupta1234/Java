package String;

import Tree.Maximum_Depth_of_Binary_Tree.TreeNode;

public class Check_Balanced_String {

	public static void main(String[] args) {
		String s= "1234";
		System.out.println(Check_Balanced_String(s));
	}

	public static boolean Check_Balanced_String(String s) {
		int even =0;
		int odd=0;
		
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			
			if (i%2==0) {
				even = even +ch-'0';
			}else {
				odd = odd +ch-'0';
			}
		}
		
		return odd==even;
	}
}

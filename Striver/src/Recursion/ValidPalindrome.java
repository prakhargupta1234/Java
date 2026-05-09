package Recursion;

public class ValidPalindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "0p";
		s = s.toLowerCase();
		String ans = s.replaceAll("[^a-z0-9]", "");

		System.out.println(IsPalindrome(ans, 0, ans.length()));
	}

	
	public static boolean IsPalindrome(String ans, int i, int n) {
		if (i >= n / 2) {
			return true;
		}
		if (ans.charAt(i) != ans.charAt(n - i - 1)) {
			return false;
		}
		return IsPalindrome(ans, i + 1, n);
	}

}

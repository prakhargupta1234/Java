package Recursion;

public class ValidPalindromII {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "abc";
		System.out.println(isPalindrome(s));
	}

	public static boolean isPalindrome(String s) {
		
	
		int i = 0;
		int j = s.length() - 1;
		while (i <j) {
			if (s.charAt(i) == s.charAt(j)) {
				i++;
				j++;
			} else {
				return IsPalindrome(s, i+1,j)|| IsPalindrome(s, i,j-1);
			}
		}
		return true;
	}
	public static boolean IsPalindrome(String s, int i, int j) {
		
		while (i<j) {
			if (s.charAt(i)!= s.charAt(j)) {
				return false;
			}
			i++;
			j--;
		}
		
		return true;
	}
	
	
}

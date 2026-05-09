package Lec13;

public class palindrome_string {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(check("naman"));
	}
	public static boolean check(String s1)
	{
		int i=0;
		int j = s1.length()-1;
		while (i<j) {
			if (s1.charAt(i) != s1.charAt(j) ) {
				return false;
			}
			i++;
			j--;
		}
		return true;
	}

}

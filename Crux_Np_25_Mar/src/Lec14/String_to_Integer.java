package Lec14;

public class String_to_Integer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

	}
	public static void printallSubstring(String s) {
		for (int len = 1; len <= s.length(); len++) {
			for (int j = len; j <= s.length(); j++) {
				int i=j-len;
				System.out.println(s.substring(i, j));
			}
		}
	}

}

package String;

public class Longest_Common_Prefix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String[] arr = { "dog", "racecar", "car" };
		System.out.println(Longest_Common_Prefix(arr));
	}

	public static String Longest_Common_Prefix(String[] arr) {
		if (arr.length == 0) {
			return "";
		}

		if (arr.length == 1) {
			return arr[0];
		}

		String ans = arr[0];

		for (int i = 1; i < arr.length; i++) {
			String s = arr[i];

			if (s.charAt(0) != ans.charAt(0)) {
				return "";
			}

			
			for (int j = 1; j < ans.length(); j++) {
				if ( j < s.length()) {
					if (ans.charAt(j) != s.charAt(j)) {
						ans = ans.substring(0, j);
						break;
					}
				}
				else {
					ans= ans.substring(0,j);
					break;
				}

			}
		}

		return ans;

	}
}

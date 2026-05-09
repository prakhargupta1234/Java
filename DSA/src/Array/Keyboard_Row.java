package Array;

import java.util.ArrayList;
import java.util.List;

public class Keyboard_Row {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String[] arr = { "adsdf","sfd" };
		String[] r = Keyboard_Row(arr);
		for (int i = 0; i < r.length; i++) {
			System.out.print(r[i] + " ");
		}

	}
	// qwertyuiop
	// asdfghjkl
	// zxcvbnm

	public static String[] Keyboard_Row(String[] arr) {
		List<String> ll = new ArrayList<String>();
		for (int i = 0; i < arr.length; i++) {

			if (isitpossible(arr[i])) {
				ll.add(arr[i]);
			}
		}

		String[] ans = new String[ll.size()];
		for (int i = 0; i < ans.length; i++) {
			ans[i] = ll.get(i);
		}

		return ans;
	}

	private static boolean isitpossible(String s) {
		// TODO Auto-generated method stub
		int row = isitsamerow(s.charAt(0));
		for (int i = 1; i < s.length(); i++) {
			int row1 = isitsamerow(s.charAt(i));
			if (row != row1) {
				return false;
			}

		}
		return true;
	}

	private static int isitsamerow(char ch) {
		ch = Character.toUpperCase(ch);
		if (ch == 'Q' || ch == 'W' || ch == 'E' || ch == 'R' || ch == 'T' || ch == 'Y' || ch == 'U' || ch == 'I'
				|| ch == 'O' || ch == 'P') {
			return 1;
		} else if (ch == 'A' || ch == 'S' || ch == 'D' || ch == 'F' || ch == 'G' || ch == 'H' || ch == 'J' || ch == 'K'
				|| ch == 'L') {
			return 2;
		} else {
			return 3;
		}
	}

}

package String;

import java.util.HashMap;

public class Isomorphic_Strings {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	public static  boolean Isomorphic_Strings(String s, String t) {
		HashMap<Character, Character> map = new HashMap<Character, Character>();
		HashMap<Character, Boolean> used = new HashMap<Character, Boolean>();
		if (s.length() != t.length()) {
			return false;
		}

		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);

			if (map.containsKey(ch) == false) {
				if (used.containsKey(t.charAt(i))) {
					return false;
				} else {
					map.put(ch, t.charAt(i));
					used.put(t.charAt(i), true);
				}
			} else {
				Character sh = map.get(ch);
				if (sh.equals(t.charAt(i)) == false) {
					return false;
				}
			}
		}

		return true;
	}

}

package HashTable;

import java.util.HashMap;

public class Word_Pattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

    public static boolean Word_Pattern(String pattern, String s) {
        String[] arr= s.split(" ");
        HashMap<Character, String> map = new HashMap<Character, String>();
        HashMap<String, Boolean> used= new HashMap<String, Boolean>();
        
        if (pattern.length()!= arr.length) {
			return false;
		}
        for (int i = 0; i < pattern.length(); i++) {
			char ch= pattern.charAt(i);
			
			if (map.containsKey(ch)==false) {
				if (used.containsKey(arr[i])) {
					return false;
				}else {
					map.put(ch, arr[i]);
					used.put(arr[i], true);
				}
			}else {
				String sh= map.get(ch);
				if (sh.equals(arr[i])==false) {
					return false;
				}
			}
		}
        
        return true;
    }
}

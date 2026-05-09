package DailyQuestions;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Vowel_Spellchecker {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String[] arr1= {"KiTe","kite","hare","Hare"};
		String[] arr2= {"kite","Kite","KiTe","Hare","HARE","Hear","hear","keti","keet","keto"};
		System.out.println(Vowel_Spellchecker(arr1, arr2));
	}

	public static String[] Vowel_Spellchecker(String[] wordlist, String[] queries) {
		Set<String> set = new HashSet<String>();
		List<String> ll = new ArrayList<String>();

		for (int i = 0; i < wordlist.length; i++) {
			set.add(wordlist[i]);
		}
		
		

		for (int i = 0; i < queries.length; i++) {
			String s = queries[i];
			if (set.contains(s)) {
				ll.add(s);
				continue;
				///break;
				
			}
			 boolean possible = false;
			    for (int j = 0; j < wordlist.length; j++) {
			        if (s.equalsIgnoreCase(wordlist[j])) { 
			            ll.add(wordlist[j]);
			            possible = true;
			            break;
			        }
			    }
			    if (possible) continue;

			
			for (int j = 0; j < wordlist.length; j++) {

				if (isitpossible(s, wordlist[j])) {
					ll.add(wordlist[j]);
					possible = true;
					break;
				}
			}
			if (!possible) {
				ll.add("");
			}

			
		}
		
		String[] ans= new String[ll.size()];
		for (int j = 0; j < ans.length; j++) {
			ans[j]= ll.get(j);
		}
		System.out.println(ll);
		return ans;
	}

	private static boolean isitpossible(String s, String string) {
		if (s.length() != string.length()) {
			return false;
		}

		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			char ch2 = string.charAt(i);
			if (isvowel(ch2) && isvowel(ch)) {
				continue;
			} else if (isvowel(ch2) || isvowel(ch)) {
				return false;
			} else {
				if (Character.toLowerCase(ch) == Character.toLowerCase(ch2)) {
			        continue;
			    } else {
			        return false;
			    }
			}
		}

		return true;

	}

	public static boolean isvowel(char ch) {
		ch = Character.toLowerCase(ch);
		if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
			return true;
		}

		return false;
	}

}

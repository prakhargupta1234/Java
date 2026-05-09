package HashTable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Find_Common_Characters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String[] arr = { "bella", "label", "roller" };
		System.out.println(Find_Common_Characters(arr));
	}

	public static List<String> Find_Common_Characters(String[] arr) {
		List<String> ll = new ArrayList<String>();

		int[] freq = new int[26];
		String s = arr[0];
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			freq[ch - 'a']++;
		}

		for (int i = 1; i < arr.length; i++) {
			int[] freq2 = new int[26];
			String str = arr[i];
			for (int j = 0; j < str.length(); j++) {
				char ch = str.charAt(j);
				freq2[ch - 'a']++;
			}

			for (int k = 0; k < freq2.length; k++) {

				freq[k] = Math.min(freq[k], freq2[k]);

			}
		}

		for (int i = 0; i < freq.length; i++) {
			while (freq[i] > 0) {
				ll.add(String.valueOf((char) (i + 'a')));
				freq[i]--;
			}
		}
		return ll;

	}
}

package HashTable;

import java.util.HashMap;
import java.util.Set;

public class Minimum_Number_of_Steps_to_Make_Two_Strings_Anagram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String s="leetcode";
String t="practice";
System.out.println(Minimum_Number_of_Steps_to_Make_Two_Strings_Anagram(s, t));
	}

	public static int Minimum_Number_of_Steps_to_Make_Two_Strings_Anagram(String s, String t) {
		HashMap<Character, Integer> map = new HashMap<Character, Integer>();
		for (int i = 0; i < s.length(); i++) {
			if (map.containsKey(s.charAt(i))) {
				map.put(s.charAt(i), map.get(s.charAt(i))+1);
			}else {
				map.put(s.charAt(i), 1);
			}
		}
		
		int c=0;
		for (int i = 0; i < t.length(); i++) {
			if (map.containsKey(t.charAt(i))&&map.get(t.charAt(i))>0) {
				map.put(t.charAt(i), map.get(t.charAt(i))-1);
			}
			
		}
	
		for (Character i  : map.keySet()) {
			int x=map.get(i);
			if (x>0) {
				c= c+x;
			}
		}
		
		return c;
	}
}

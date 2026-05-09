package Lec38;
import java.util.*;
public class Group_Anagrams {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String [] arr= {"eat","tea","tan","ate","nat","bat"};
	}

	 public List<List<String>> groupAnagrams(String[] strs) {
	        HashMap<String, List<String>>  map= new HashMap<String, List<String>>();
	        for (int i = 0; i < strs.length; i++) {
				String key= getKey(strs[i]);
				if (!map.containsKey(key)) {
					map.put(key, new ArrayList<String>());
					
				}
				map.get(key).add(strs[i]);
			}
	        
	        List<List<String>> ans= new ArrayList<List<String>>();
	        for (String key : map.keySet()) {
				ans.add(map.get(key));
			}
	        return ans;
	        
	    }

	private String getKey(String s) {
		int[] freq= new int[26];
		for (int i = 0; i < s.length(); i++) {
			char ch= s.charAt(i);
			freq[ch-'a']++;
			
		}
		
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < freq.length; i++) {
			sb.append(freq[i]+" ");
		}
		return sb.toString();
	}
}

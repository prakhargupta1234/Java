package Lec13;

public class character_count {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s= "prakhar";
		character_ct(s);
	}
	public static void character_ct(String s) {
	        int[] freq= new int[26];
	        for (int i = 0; i < s.length(); i++) {
				int idx= s.charAt(i)-'a';
				freq[idx]++;
			}
	        for (int i = 0; i < freq.length; i++) {
				if (freq[i]!=0) {
					char ch= (char)('a'+i);
					System.out.println(ch+" "+freq[i]);
				}
			}
	    }
	

}

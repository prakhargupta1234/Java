package String;

public class Valid_Anagram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="rat";
		String y="cat";
		System.out.println(Valid_Anagram(s, y));
	}
	
	public static boolean Valid_Anagram(String s, String t) {
        int[] freqs= new int [26];
        int[] freqt= new int [26];
        
        for (int i = 0; i < s.length(); i++) {
			int idx= s.charAt(i)-'a';
			freqs[idx]++;
		}
        
        
        for (int i = 0; i < t.length(); i++) {
			int idx= t.charAt(i)-'a';
			freqt[idx]++;
		}
        
        
        for (int i = 0; i < freqt.length; i++) {
			if (freqs[i]>0||freqt[i]>0) {
				if (freqs[i]!= freqt[i]) {
					return false;
				}
			}
		}
        
        return true;
    }

}

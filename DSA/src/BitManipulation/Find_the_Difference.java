package BitManipulation;

public class Find_the_Difference {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s= "";
		String t= "y";
		System.out.println(FindTheDifference(s, t));
	}

	public static char FindTheDifference(String s, String t) {
//		int[] freqs = new int[26];
//		int[] freqt = new int[26];
//
//		for (int i = 0; i < s.length(); i++) {
//			int idx = s.charAt(i) - 'a';
//			freqs[idx]++;
//		}
//
//		for (int i = 0; i < t.length(); i++) {
//			int idx = t.charAt(i) - 'a';
//			freqt[idx]++;
//		}
//		
//		for (int i = 0; i < freqt.length; i++) {
//			if (freqt[i]>0) {
//				if (freqs[i]!= freqt[i]) {
//					int ch= 'a'+i;
//					char ans= (char)ch;
//					return ans;
//				}
//			}
//		}
//		return ' ';
		
		char ans=0;
		for (int i = 0; i < s.length(); i++) {
			char ch= s.charAt(i);
			ans= (char) (ans^ch);
		}
		
		
		for (int i = 0; i < t.length(); i++) {
			char ch= t.charAt(i);
			ans= (char) (ans^ch);
		}
		
		return ans;

	}
}

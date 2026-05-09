package String;

public class Find_Most_Frequent_Vowel_and_Consonant {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="aeiaeia";
		System.out.println(Find_Most_Frequent_Vowel_and_Consonant(s));
	}

	private static int  Find_Most_Frequent_Vowel_and_Consonant(String s) {
		
		int vowel=0;
		int cons=0;
		int[] freqv= new int[26];
		int[] freqc= new int[26];
		for (int i = 0; i < s.length(); i++) {
			char ch= s.charAt(i);
			if (isvowel(ch)) {
				int idx= ch-'a';
				freqv[idx]++;
			}else {
				int idx= ch-'a';
				freqc[idx]++;
			}
		}
		
		for (int i = 0; i < freqv.length; i++) {
			vowel= Math.max(vowel, freqv[i]);
		}
		
		for (int i = 0; i < freqc.length; i++) {
			cons= Math.max(cons, freqc[i]);
		}
		
		return cons+vowel;
		
		
	}

	private static boolean isvowel(char ch) {

		if (ch=='a'|| ch=='e'|| ch=='i'|| ch=='o'|| ch=='u' ) {
			return true;
		}
		return false;
	}

}

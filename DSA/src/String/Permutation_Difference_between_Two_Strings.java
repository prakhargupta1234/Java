package String;

public class Permutation_Difference_between_Two_Strings {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

			String s="abc";
			String t="bac";
			System.out.println(Permutation_Difference_between_Two_Strings(s, t));
			
	}
	
	 public static int Permutation_Difference_between_Two_Strings(String s, String t) {
	        
		 int ans=0;
		 for (int i = 0; i < s.length(); i++) {
			 char chi= s.charAt(i);
			for (int j = 0; j < t.length(); j++) {
				char chj= t.charAt(j);
				if (chi==chj) {
					ans= ans+Math.abs(i-j);
				}
			}
		}
		 
		 return ans;
	    }

}

package String;

public class Consecutive_Characters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="cc";
		//String s="abbcccddddeeeeedcba";
		System.out.println(Consecutive_Characters(s));
	}

	public static int Consecutive_Characters(String s) {
		int ans=0;
		int c=1;
		char ch = s.charAt(0);
		for (int i = 1; i < s.length(); i++) {
			if (s.charAt(i)==ch) {
				c++;
			}else  {
				ans= Math.max(ans, c);
				ch= s.charAt(i);
				c=1;
			}
		}
		
		ans= Math.max(ans, c);;
		return ans;
	}

}

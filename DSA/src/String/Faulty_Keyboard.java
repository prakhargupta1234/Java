package String;

public class Faulty_Keyboard {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "string";
		System.out.println(Faulty_Keyboard(s));
	}

	public static String Faulty_Keyboard(String s) {
		String ans = "";
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (ch == 'i') {
				ans=reverse(ans);
			} else {
				ans = ans + ch;
			}
		}
		return ans;
	}

	public static String reverse(String s) {
		return s = new StringBuilder(s).reverse().toString();
	}
}

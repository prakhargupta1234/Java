package String;

public class Maximum_Number_of_Words_You_Can_Type {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String text = "leet code";
		String brokenLetters = "lt";
		System.out.println(Maximum_Number_of_Words_You_Can_Type(text, brokenLetters));
	}

	public static int Maximum_Number_of_Words_You_Can_Type(String text, String brokenLetters) {
		int ans = 0;
		String[] arr = text.split("\\s");
		for (String word : arr) {
			String s = word;
			boolean exist = true;
			char[] ch = s.toCharArray();
			for (int i = 0; i < ch.length; i++) {
				if (brokenLetters.contains(String.valueOf(ch[i]))) {
					exist = false;
					break;
				}
			}

			if (exist) {
				ans++;
			}

		}

		return ans;
	}
}

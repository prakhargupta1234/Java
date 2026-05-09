package String;

public class Check_if_Numbers_Are_Ascending_in_a_Sentence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "hello world 5 x 5";
		System.out.println(Check_if_Numbers_Are_Ascending_in_a_Sentence(s));
	}

	public static boolean Check_if_Numbers_Are_Ascending_in_a_Sentence(String s) {
		String[] arr = s.split(" ");
		int n = s.length();
		int[] ans = new int[n];
		int idx = -1;

		for (int i = 0; i < arr.length; i++) {
			String ch = arr[i];
			if (isNumber(ch)) {

				int num = Integer.parseInt(ch);
				if (idx >= num) {
					return false;
				}
				idx = num;

			}
		}

		return true;

	}

	public static boolean isNumber(String s) {
		try {
			Integer.parseInt(s); // or Double.parseDouble(s)
			return true;
		} catch (NumberFormatException e) {
			return false;
		}
	}
}

package String;

public class Reverse_Vowels_of_a_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "IceCreAm";
		System.out.println(Reverse_Vowels_of_a_String(s));
	}

	public static String Reverse_Vowels_of_a_String(String s) {
		char[] arr = s.toCharArray();
		int i = 0;
		int j = arr.length - 1;
		while (i < j) {
			if (isvowel(arr[i]) && isvowel(arr[j])) {
				char temp = arr[i];
				arr[i] = arr[j];
				arr[j] = temp;
				i++;
				j--;

			} else if (isvowel(arr[i])) {
				j--;
			} else if (isvowel(arr[j])) {
				i++;
			} else {
				i++;
				j--;
			}
		}

		String ans = "";
		for (int k = 0; k < arr.length; k++) {
			ans = ans + arr[k];
		}

		return ans;
	}

	public static boolean isvowel(char ch) {
		ch = Character.toUpperCase(ch);
		if (ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
			return true;
		}
		return false;
	}
}

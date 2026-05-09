package Lec17;

public class is_present {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "abcbhjcijai";
		char ch ='a';
		int i =2;
		System.out.println(Is_Preasent(str,ch , i));

	}

	public static boolean Is_Preasent(String str, char ch, int i) {
		for (int j = i+1; j < str.length(); j++) {
			if (str.charAt(j)==ch) {
				return true;
			}
			
		}
		return false;
	}

}

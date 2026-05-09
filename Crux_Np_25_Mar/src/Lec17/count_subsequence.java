package Lec17;

public class count_subsequence {

	public static void main(String[] args) {
		String ques = "abc";
		System.out.println(count(ques, ""));
//		//System.out.println();
//		System.out.println("\n"+val);
	}
	public static int count(String ques, String ans) {
		if (ques.length() == 0) {
			System.out.print(ans+" ");
			return 1;
		}
		char ch = ques.charAt(0);
		int x =	count(ques.substring(1), ans);
		int y = count(ques.substring(1), ans + ch);
		return x+y;
	}
}

//	static int val =0;
//	public static void print(String ques, String ans) {
//		if (ques.length() == 0) {
//			System.out.print(ans+" ");
//			val++;
//			return;
//		}
//		char ch = ques.charAt(0);
//		print(ques.substring(1), ans);
//		print(ques.substring(1), ans + ch);
//	}
//
//}

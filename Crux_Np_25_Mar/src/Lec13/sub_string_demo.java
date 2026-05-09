package Lec13;

public class sub_string_demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "CodingBlocks";

		System.out.println(s.substring(1, 5));
		System.out.println(s.substring(2));
		System.out.println(s.substring(0,4));
		System.out.println(s.substring(1, 1));
		String str = s.substring(1, 1);
		System.out.println(str.length());
		System.out.println(s.substring(1, 4));

	}

}

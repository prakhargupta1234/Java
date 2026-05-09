package Lec13;

public class String_Compare_To {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1= "Ankita";
		String s2= "Ankit";
		System.out.println(s1.compareTo(s2));
		String s3= "Komal";
		String s4= "Kunal";
		System.out.println(s3.compareTo(s4));
		System.out.println(compareTo(s1, s2));
		System.out.println(compareTo(s3, s4));
		System.out.println(compareTo(s1, s3));
		System.out.println(compareTo(s2, s4));

	}
	public static int compareTo(String s1, String s2) {
		if (s1==s2) {
			return 0;
		}
		int n = Math.min(s1.length(), s2.length());
		for (int i = 0; i < n; i++) {
			if (s1.charAt(i) != s2.charAt(i)) {
				return  s1.charAt(i)-s2.charAt(i);
				
			}
		}
		return s1.length()-s2.length();
	}

}

package Lec37;

public class String_Builder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StringBuffer sb= new StringBuffer();
		System.out.println(sb.capacity());
		sb.append("abc");
		sb.append(1);
		sb.append(false);
		sb.append('a');
		System.out.println(sb);
		System.out.println(sb.length());
		System.out.println(sb.charAt(2));
		System.out.println(sb.substring(1,3));
		System.out.println(sb.replace(1, 1, "a"));
		System.out.println(sb.reverse());
		String s= sb.toString();
	}

	
}

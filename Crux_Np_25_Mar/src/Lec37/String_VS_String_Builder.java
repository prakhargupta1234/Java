package Lec37;



public class String_VS_String_Builder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Strg();
		String_Builder();
	}
	public static void Strg() {
		String s="";
		for (int i = 0; i < 10000; i++) {
			s=s+i;
		}
	}
	
	public static void String_Builder() {
		StringBuilder sb= new StringBuilder();
		for (int i = 0; i < 10000; i++) {
			sb.append(i);
		}
	}

}

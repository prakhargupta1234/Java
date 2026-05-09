package String;

public class Calculate_Digit_Sum_of_a_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "11111222223";
		int k = 3;
		System.out.println(Calculate_Digit_Sum_of_a_String(s, k));
	}

	public static String Calculate_Digit_Sum_of_a_String(String s, int k) {
		
		if (s.length()==1) {
			return s;
		}
		while (s.length()>k) {
			StringBuilder ans= new StringBuilder();
			int sum =0;
			int c=0;
			
			for (int i = 0; i < s.length(); i++) {
				sum = sum + (s.charAt(i)-'0');
				c++;
				
				
				if (c==k|| i==s.length()-1) {
					ans.append(sum);
					sum =0;
					c=0;
				}
			}
			
			s= ans.toString();
		}
		
		
		return s;
	}
	
	

}

package String;

public class Largest3SameDigitNumberinString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="42352338";
		System.out.println(Largest3SameDigit(s));
		
	}
	 public static  String Largest3SameDigit(String s) {
	        String ans="";
	        for (int i = 0; i <s.length()-2; i++) {
	        	char ch1 = s.charAt(i);
	        	char ch2 = s.charAt(i+1);
	        	char ch3 = s.charAt(i+2);
				if (ch1== ch2&&ch2==ch3) {
					
					if (ans.length()<1) {
						ans = String.valueOf(ch1);
					}
					else {
						int n1= Integer.parseInt(ans);
						int n2= Integer.parseInt(String.valueOf(ch1));
						if (n1<n2) {
							ans = String.valueOf(n2);	
						}
					}
					
					
				}
			}
	        
	        
	       
				return ans+ans+ans;
			
	    }
}

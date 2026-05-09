package Math;

public class Maximum_69_Number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 9999;
		System.out.println(Maximum_69_Number(n));
	}
	 public static  int Maximum_69_Number (int num) {
//		 
//	        int n = num;
//	        
//	        String s= String.valueOf(n);
//	        int max= num;
//	 
//	        for (int i = 0; i < s.length(); i++) {
//	            String ans="";
//				if (s.charAt(i)=='6') {
//					ans= "9";
//				}else {
//					ans= "6";
//				}
//				
//				ans= s.substring(0,i)+ans+s.substring(i+1);
//				
//				max= Math.max(max, Integer.parseInt(ans));
//			}
//	        return max;
	        
		 char [] ch= String.valueOf(num).toCharArray();
		 for (int i = 0; i < ch.length; i++) {
			if (ch[i]=='6') {
				ch[i]='9';
				break;
			}
			
		}
		 return  Integer.parseInt(new String(ch));
	       
	       
	        
	    }

}

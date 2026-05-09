package String;

public class Sorting_the_Sentence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String s="is2 sentence4 This1 a3";
System.out.println(Sorting_the_Sentence(s));
	}

	 public static String Sorting_the_Sentence(String s) {
	        String[] arr= s.split(" ");
	        String [] ans= new String[arr.length];
	        
	        for (int i = 0; i < arr.length; i++) {
				String ch= arr[i];
				int idx= Integer.parseInt(ch.valueOf(ch.charAt(ch.length()-1)));
				ans[idx-1]= ch.substring(0,ch.length()-1);
			}
	        
//	        String str= "";
//	        for (int i = 0; i < ans.length; i++) {
//				str= str+" "+ans[i];
//			}
	        
	        return String.join(" ", ans);
	    }
}

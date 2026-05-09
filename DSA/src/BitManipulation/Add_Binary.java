package BitManipulation;

public class Add_Binary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String a = "11";
		String b = "10";
		System.out.println(AddBinary(a, b));
	}

	public static String AddBinary(String a, String b) {
		String ans="";
		int i=a.length()-1;
		int j= b.length()-1;
		int carry=0;
		while (i>=0||j>=0||carry==1) {
			int ival= i>=0? a.charAt(i)-'0':0;
			int jval= j>=0?b.charAt(j)-'0':0;
			i--;
			j--;
			int sum = ival+ jval+carry;
			ans= (sum%2)+ans;
			carry= sum/2;
		}
		
		return ans;
	}
}

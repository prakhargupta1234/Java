package Lec28;

public class Count_Set_Bit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n =0;
		System.out.println(isSet(n));
		System.out.println(Fast_isSet(n));

	}
	
	public static int Fast_isSet(int n) {
		int c=0;
		while (n>0) {
			c++;
			n =n&(n-1);
		}
		return c;
	}
	public static int isSet(int n) {
		int c=0;
		while (n>0) {
			if ((n&1)!=0) {
				c++;
			}
			n= n>>1;
		}
		
		return c;
	}
}

package Lec28;

public class Magic_Number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 13;
		System.out.println(Magic_Number(n));
		
	}
	public static int  Magic_Number(int n) {
		int mul=5;
		int ans=0;
		while (n>0) {
			if ((n&1)!=0) {
				ans= ans+mul;
			}
			mul = mul*5;
			n=n>>1;
		}
		return ans;
		
		
		
	}

}

package Math;

public class Number_of_Common_Factors {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int  a=25;
		int b= 30;
		System.out.println(Number_of_Common_Factors(a, b));
	}

	public static int Number_of_Common_Factors(int a, int b) {
		int hcf=hcf_Of_Numbers(a,b);
		int c=0;
		int x= hcf;
		int i=1;
		for (;i<=x;) {
			if (x%i==0) {
				c++;
				
			}
				i++;
			
		}
		
		return c;
	}

	private static int hcf_Of_Numbers(int a, int b) {
		
		while (a>0&&b>0) {
			if (a>b) {
				a= a%b;
			}else {
				b=b%a;
			}
		}
		if ( a>0) {
			return a;
		}else {
			return b;
		}
	}
}

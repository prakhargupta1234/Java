package BitManipulation;

public class DivideTwoIntegers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int x=10;
		int y=3;
		System.out.println(Divide(x, y));
	}

	
	 public static int Divide(int dividend, int divisor) {
	      
		 int x=divisor;
		 int c=0;
		 while (x>0) {
			c++;
			x>>=1;
		}
		 
		 int rem=0;
		 int quo=0;
		 int pos=0;
		 
//		 System.out.println(c);
//		dividend>>=(c-1);
//		System.out.println(dividend);
		 
		
		 while (dividend>0) {
			if (rem>=c) {
				if ((dividend&1)!=0) {
					quo=quo+(pos<<1);
				}
				
				
				pos++;
			}
			dividend>>=1;
			rem++;
			
		}
		 return quo;
		
	    }
}

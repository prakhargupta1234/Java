package BitManipulation;

public class SmallestNumberWithAllSetBits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n =3;
		System.out.println(SmallestNumberWithAllSetBits(n));
	}
	
	 public static int SmallestNumberWithAllSetBits(int n) {
	        int c=0;
	        while (n>0) {
				c++;
				n>>=1;
			}
	       
	        int x= 1<<c;
	        return x-1;
	        
	    }

}

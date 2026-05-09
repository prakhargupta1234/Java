package BitManipulation;

public class Hamming_Distance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int x=4;
		int y= 1;
		
		System.out.println(Hamming_Distance(x, y));
	}

	  public static  int Hamming_Distance(int x, int y) {
	        int r= x^y;
	        int c=0;
	         while (r>0) {
				if ((r&1)!=0) {
					c++;
				}
				r>>=1;
			}
	         
	         return c;
	    }
}

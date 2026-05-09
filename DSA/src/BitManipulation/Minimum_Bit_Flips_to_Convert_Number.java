package BitManipulation;

public class Minimum_Bit_Flips_to_Convert_Number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int x= 3;
		int y= 4;
		System.out.println(Minimum_Bit(x, y));
	}
	 public static int Minimum_Bit(int start, int goal) {
	        int r= start^goal;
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

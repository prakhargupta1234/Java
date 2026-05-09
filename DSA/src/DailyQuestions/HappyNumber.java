package DailyQuestions;

public class HappyNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}
	  public static boolean IsHappy(int n) {
	        
	    }
	  
	  public static double SquareSum(int n) {
		  int countdigit=0;
		  int x=n;
		  while (n>0) {
			countdigit++;
			n = n/10;
		}
		  
		  
		  int p = countdigit;
		  
		  double square= 0;
		  while (x>0) {
			int rem = x%10;
			square= square+ Math.pow(rem, p);
			x=x/10;
		}
		  return square;
		  
	  }
}

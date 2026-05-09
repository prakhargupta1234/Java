package Math;


public class Sum_of_Digits_in_Base_K {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n= 34; 
		int k =6;
		System.out.println(Sum_of_Digits(n, k));
	}

	  public static int Sum_of_Digits(int n, int k) {
	        int ans=0;
	        int count =0;
	        while (n>0) {
				int rem = n%k;
				ans= rem+ans;
				n = n/k;
			}
//	        int sum=0;
//	        n= Integer.parseInt(ans);
//	        while (n>0) {
//				int rem = n%10;
//				sum= sum+rem;
//				n= n/10;
//			}
//	        
//	        return sum;
	        
	        return ans;
	    }
}

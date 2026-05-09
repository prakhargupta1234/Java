package Math;

public class Convert_Integer_to_the_Sum_of_Two_No_Zero_Integers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=2;
		int[] r= Convert_Integer_to_the_Sum_of_Two_No_Zero_Integers(n);
		for (int i = 0; i < r.length; i++) {
			System.out.print(r[i]+" ");
		}
		
	}
	
    public static int[] Convert_Integer_to_the_Sum_of_Two_No_Zero_Integers(int n) {
        for (int i = 1; i <n; i++) {
			if (isitpossible(i,n-i)) {
				return new int[] {i,n-i};
			}
		}
        
        return new int[] {-1,-1};
    }

	private static boolean isitpossible(int i, int j) {
		
		while (i>0) {
			int rem= i%10;
			if ( rem==0) {
				return false;
			}
			i=i/10;
		}
		
		
		while (j>0) {
			int rem= j%10;
			if ( rem==0) {
				return false;
			}
			j=j/10;
		}
		
		return true;
	}

}

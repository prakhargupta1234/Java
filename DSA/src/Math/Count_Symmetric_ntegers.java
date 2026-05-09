package Math;

public class Count_Symmetric_ntegers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int low = 1200;
		int high = 1230;
		System.out.println(Count_Symmetric_ntegers(low, high));
	}
	

	public static int Count_Symmetric_ntegers(int low, int high) {
		int c=0;
		for (int i = low; i <= high; i++) {
			if (isitpossible(i)) {
				c++;
			}
		}
		
		return c;
	}


	private static boolean isitpossible(int i) {
		
		String s= String.valueOf(i);
		if (s.length()%2!=0) {
			return false;
		}
		char [] ch= s.toCharArray();
		int l=0;
		int h= s.length()-1;
		int sum1=0;
		int sum2=0;
		while (l<h) {
			int n1= ch[l]-'0';
			int n2= ch[h]-'0';
			sum1= sum1+n1;
			sum2= sum2+n2;
			l++;
			h--;
			
		}
		
		return sum1==sum2;
	}
}

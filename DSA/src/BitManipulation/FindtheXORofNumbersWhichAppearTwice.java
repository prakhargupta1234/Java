package BitManipulation;

public class FindtheXORofNumbersWhichAppearTwice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {1,2,1,3};
		System.out.println(FindtheXORofNumber(arr));
	}

	public static int FindtheXORofNumber(int[] arr) {
		int [] freq = new int [51];
		
		for (int i = 0; i <arr.length; i++) {
			int idx= arr[i];
			freq[idx]++;
		}
		int ans=0;
		for (int i = 0; i < freq.length; i++) {
			if (freq[i]>1) {
				//System.out.println(freq[i]);
				ans= ans^i;
			}
		}
		return ans;
	}
	
}

package DailyQuestions;

public class Count_Elements_With_Maximum_Frequency {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {1,2,2,3,1,4};
		System.out.println(Count_Elements_With_Maximum_Frequency(arr));
	}

	 public static int Count_Elements_With_Maximum_Frequency(int[] arr) {
	        int freq[]= new int [120];
	        for (int i = 0; i < arr.length; i++) {
				freq[arr[i]]++;
			}
	        
	        int max=0;
	        for (int i = 0; i < freq.length; i++) {
				if (freq[i]>max) {
					max=freq[i];
				}
			}
	        
	        int ans=0;
	        for (int i = 0; i < freq.length; i++) {
				if (freq[i]== max) {
					ans= ans+freq[i];
				}
			}
	        
	        return ans;
	    }
}

package BitManipulation;

public class Total_Hamming_Distance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr= {4,14,2};
		System.out.println(Total_Hamming_Distance(arr));
	}

	 public static  int Total_Hamming_Distance(int[] arr) {
	        int count =0;
	        for (int i = 0; i < arr.length-1; i++) {
	        	int c=0;
				for (int j = i+1; j < arr.length; j++) {
					
					int x= arr[i];
					int y= arr[j];
					 int r= x^y;
					 while (r>0) {
						 
						 if ((r&1)!=0) {
							c++;
						}
						r>>=1;
					}
					 //System.out.println(c);
					 
				}
				count= count+c;
			}
	        
	        return count;
	    }
}

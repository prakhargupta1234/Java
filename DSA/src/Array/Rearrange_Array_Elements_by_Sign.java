package Array;

public class Rearrange_Array_Elements_by_Sign {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {3,1,-2,-5,2,-4};
	}

	 public static int[] Rearrange_Array_Elements_by_Sign(int[] arr) {
	        int i=0;
	        int j=1;
	        int [] ans= new int[arr.length];
	        for (int k = 0; k < arr.length; k++) {
				if (arr[k]>0) {//positive
					ans[i]= arr[k];
					i+=2;
				}else {//negative
					ans[j]= arr[k];
					j+=2;
				}
			} 
	        
	        return ans;
	    }
}

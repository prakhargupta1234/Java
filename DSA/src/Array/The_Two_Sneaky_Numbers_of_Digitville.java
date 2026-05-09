package Array;

import java.util.ArrayList;
import java.util.List;

public class The_Two_Sneaky_Numbers_of_Digitville {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {0,3,2,1,3,2};
	}

	
public static  int[] The_Two_Sneaky_Numbers(int[] arr) {
        List<Integer> ll = new ArrayList<Integer>();
        int n= arr.length;
        int[] freq= new int[n+1];
        for (int i = 0; i < arr.length; i++) {
			int idx= arr[i];
			freq[idx]++;
		}
        
        for (int i = 0; i < freq.length; i++) {
			if (freq[i]==2) {
				ll.add(i);
			}
		}
        
        int [] ans= new int[ll.size()];
        for (int i = 0; i < ans.length; i++) {
			ans[i]= ll.get(i);
		}
        
        return ans;
    }
}

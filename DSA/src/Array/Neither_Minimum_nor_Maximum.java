package Array;

import java.time.chrono.MinguoChronology;

public class Neither_Minimum_nor_Maximum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {3,2,1,4};
		System.out.println(Neither_Minimum_nor_Maximum(arr));
	}

public static int Neither_Minimum_nor_Maximum(int[] arr) {
        int max= -1;
        int min= 101;
        for (int i = 0; i < arr.length; i++) {
        	if (arr[i]>max) {
				max= arr[i];
			}
        	
        	if (arr[i]<min) {
				min= arr[i];
			}
		}
        
        for (int i = 0; i < arr.length; i++) {
			if (arr[i]!= min&& arr[i]!= max) {
				return arr[i];
			}
		}
        
        return -1;
        
    }
}

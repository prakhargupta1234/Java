package Lec28;

import java.security.Identity;

public class SingleNumberIII {
	public static void main(String[] args) {
		int[] arr= {1,2,1,3,2,5};
		int [] r= SingleNumber(arr);
		for (int i = 0; i < r.length; i++) {
			System.out.println(r[i]);
		}
	}
	
    public static  int[] SingleNumber(int[] nums) {
    	
        int xor= 0;
        for (int i = 0; i < nums.length; i++) {
			xor = xor^nums[i];
		}
        
        int mask=(xor &(-xor));
        int a=0;
        for (int i = 0; i < nums.length; i++) {
			if ((mask&nums[i])!=0) {
				a= a^nums[i];
			}
		}
        int b= (xor^a);
        return new int[] {a,b};
    }
}

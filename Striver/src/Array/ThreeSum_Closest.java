package Array;

import java.util.Arrays;


public class ThreeSum_Closest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {-1,2,1,-4};
		int target=1;
		System.out.println(threeSumClosest(arr, target));
	}
	
	public static  int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int n = nums.length;
        int mindiff=Integer.MAX_VALUE;
        int ans= nums[0]+nums[1]+nums[2];
        for(int i=0;i<n-2;i++){

            int l= i+1;
            int h= n-1;
            while(l<h){
                int sum = nums[i]+nums[l]+nums[h];
            if(sum==target){
                return target;
            } 
            else if(sum<target){
                l++;
            }else{
                h--;
            }

            int diff=Math.abs(sum-target);
            if(diff<mindiff){
                mindiff= diff;
                ans= sum;
            }
            
            }
        }
        return ans;
    }

}

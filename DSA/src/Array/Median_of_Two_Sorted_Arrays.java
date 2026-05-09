package Array;

public class Median_of_Two_Sorted_Arrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr1= {1,2};
		int[] arr2= {3,4};
		System.out.println(Median_of_Two_Sorted_Arrays(arr1, arr2));
	}

	public static  double Median_of_Two_Sorted_Arrays(int[] nums1, int[] nums2) {
		int[] arr= MergeTwoAraay(nums1,nums2);
		
		int n = arr.length;
		double ans=0;
		if (n%2==0) {
			int i= n/2;
			int i2= n/2-1;
			ans=(arr[i]+arr[i2])/2.0;
		}else {
			int i=n/2;
			ans= arr[i];
		}
		
		return ans;
	}

	private static int[] MergeTwoAraay(int[] nums1, int[] nums2) {
		
		int[] arr= new int[nums1.length+nums2.length];
		int n =  nums1.length;
		int n2= nums2.length;
		int i=0;
		int j=0;
		int idx=0;
		while (i<n&& j<n2) {
			
			if (nums1[i]<nums2[j]) {
				arr[idx]= nums1[i];
				i++;
				idx++;
				
			}else {
				arr[idx]= nums2[j];
				j++;
				idx++;
			}
		}
		
		while (i<n) {
			arr[idx]= nums1[i];
			i++;
			idx++;
		}
		
		while (j<n2) {
			arr[idx]= nums2[j];
			j++;
			idx++;
		}
		
		return arr;
	}
}

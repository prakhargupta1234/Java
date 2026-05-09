package Lec20;

public class Merge_Array {

	public static void main(String[] args) {
		int[]nums1= {1,2,3,0,0,0};
		int[] nums2= {2,5,6};
		int m=3;
		int n =3;
		merge(nums1, m, nums2, n);

	}

	public static void merge(int[] nums1, int m, int[] nums2, int n) {
		int [] arr = new int[m+n];
		int idx1=0;
		 int idx2=0;
		 int k =0;
		 while (idx1<m && idx2<n) {
			if (nums1[idx1]<= nums2[idx2]) {
				arr[k]= nums1[idx1];
				k++;
				idx1++;
				
			}else {
				arr[k]= nums2[idx2];
				idx2++;
				k++;
			}
		}
		if (idx1<m) {
			for (int i = idx1; i < m; i++) {
				arr[k]= nums1[i];
				k++;
				
			}
		}
		if (idx2<n) {
			for (int i = idx2; i < n; i++) {
				arr[k]= nums2[i];
				k++;
				
			}
		}
		
		for (int i = 0; i < arr.length; i++) {
			nums1[i]=arr[i];
		}
		
		
//		for (int i = 0; i < arr.length; i++) {
//			System.out.print(nums1[i]);
//		}
	}
}

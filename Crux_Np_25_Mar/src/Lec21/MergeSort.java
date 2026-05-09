package Lec21;

public class MergeSort {

	public static void main(String[] args) {
		int[] arr= {7,5,2,4,1};
		int[] n = sort(arr, 0, arr.length-1);
		
		for (int i = 0; i < n.length; i++) {
			System.out.print(n[i]+" ");
		}
	}
	public static int[] sort(int[] arr, int si, int ei) {
		if (si==ei) {
			int[] bs= new int[1];
			bs[0]= arr[si];
			return bs;
		}
		
		int mid =(si+ei)/2;
		int[] f= sort(arr, si, mid);
		int [] s= sort(arr, mid+1, ei);
		return merge(f,s);
	}
	
	public static int[] merge(int[] nums1,  int[] nums2) {
		int m = nums1.length;
		int n = nums2.length;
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
	
		return arr;

	}

}

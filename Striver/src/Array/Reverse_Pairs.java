package Array;

import java.util.*;

public class Reverse_Pairs {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {40,25,19,12,9,6,2};
		int ans =sort(arr, 0, arr.length-1);
		
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i]+" ");
		}
		System.out.println();
		System.out.println(ans);

	}
	
	public static int sort(int[] arr, int si, int ei) {
		if (si<ei) {
			int mid  = si+(ei-si)/2;
			int left =sort(arr, si, mid);
			int right = sort(arr, mid+1, ei);
			
			int invcount = merge(arr, si, mid, ei);
			
			return left+right+invcount;
		}
		
		return 0;
		 
	}
	
	public static int merge(int[] arr, int si,int mid, int ei) {
		int j= mid+1;
		int c=0;
		for(int i= si; i<= mid;i++) {
			while(j<=ei&& arr[i]>2*arr[j]) {
				j++;
			}
			c= c+(j-(mid+1));
		}
		
		List<Integer> ll= new ArrayList<Integer>();
		int i= si;
		 j= mid+1;
		
		while (i<= mid&&j<=ei) {
			if (arr[i]<=arr[j]) {
				ll.add(arr[i]);
				i++;
			}else {
				ll.add(arr[j]);
				j++;
				
			}
		}
		
		while (i<=mid) {
			ll.add(arr[i]);
			i++;
		}
		
		while (j<=ei) {
			ll.add(arr[j]);
			j++;
		}
		
		for (int idx = 0; idx < ll.size(); idx++) {
            arr[si + idx] = ll.get(idx);
        }
		return c;

	}


}

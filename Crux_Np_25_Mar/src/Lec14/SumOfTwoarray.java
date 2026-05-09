package Lec14;

import java.util.ArrayList;

public class SumOfTwoarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr1= {1 ,0 ,2 ,9};
		int[] arr2= {3,4,5,6,7};
		sum(arr1,arr2);

	}
	public static void sum(int[] arr1, int[] arr2) {
		ArrayList< Integer> li = new ArrayList<>();
		int i = arr1.length-1;
		int j = arr2.length-1;
		int carry =0;
		while(i>=0 && j>=0) {
			int sum = carry + arr1[i]+ arr2[j];
			li.add(sum%10);
			carry = sum /10;
			j--;
			i--;
		}
		
		while(i>=0 ) {
			int sum = carry + arr1[i];
			li.add(sum%10);
			carry = sum /10;
			i--;
		}
		
		while(j>=0) {
			int sum = carry + arr2[j];
			li.add(sum%10);
			carry = sum /10;
			j--;
		}
		if (carry!=0) {
			li.add(carry);
		}
		
		for (int k = li.size()-1; k >=0; k--) {
			System.out.print(li.get(k)+" ");
			
		}
		
	}

}

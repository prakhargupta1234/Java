package Lec8;

import java.util.Scanner;

public class Trapping_Rain_Water {

	 public static void main(String args[]) {
	        Scanner sc = new Scanner(System.in);
	        int t = sc.nextInt();
	        for(int j =0; j<t ; j++){
	         int n = sc.nextInt();
	        int[] arr= new int[n];
	        for(int i =0; i<n ; i++){
	            arr[i]= sc.nextInt();
	        }
	        System.out.println(trapping2(arr));
	        }
	      

	    }

	    public static int[] trapping(int[] arr) {
			int n = arr.length;
			int[] left= new int[n];
			left[0]= arr[0];
			for (int i = 1; i < arr.length; i++) {
				left[i]= Math.max(left[i-1], arr[i]);
			}
			return left;
		}	
		public static int[] trapping1(int[] arr) {
			int n = arr.length;
			int[] right= new int[n];
			right[n-1]= arr[n-1];
			for (int i = n-2; i >=0; i--) {
				right[i]= Math.max(right[i+1], arr[i]);
			}
			return right;
		}
		
		public static int trapping2(int[] arr) {
			int[] arr1=trapping(arr);
			int[] arr2=trapping1(arr);
			int sum =0;
			for (int i = 0; i < arr.length; i++) {
				sum = sum +(Math.min(arr1[i],arr2[i]))-arr[i];
			}
			return sum;
		}	
		

	}


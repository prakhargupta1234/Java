package Array_Assignment1;

import java.util.Scanner;


public class SortingPatientSeverityLevelsinHospitals {

	public static void main(String[] args) {
		  Scanner scn=new Scanner(System.in);
	        int n = scn.nextInt(); 
	         int[] arr=new int[n];
	           for (int i = 0; i < n; i++) 
	            arr[i]=scn.nextInt();
	            sortColors(arr); 
	           for (int i = 0; i < arr.length; i++){
	              System.out.println(arr[i]);
	           }
	    }
	    public static void sortColors(int[] nums) {
	      int i =0;
	      int j = nums.length-1;
	      int k =0;
	      
	      while (k<j) {
			if (nums[k]==2) {
				swap(nums,k,j);
				j--;
			} else if (nums[k]==0) {
				swap(nums, i,k);
				i++;
				k++;
			}else{
				k++;
			}
		}
	      
	    }
		public static void swap(int[] arr, int k, int j) {
			int temp = arr[k];
			arr[k]=arr[k];
			arr[j]=temp;
		}
	}
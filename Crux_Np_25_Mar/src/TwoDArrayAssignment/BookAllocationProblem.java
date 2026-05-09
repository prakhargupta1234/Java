package TwoDArrayAssignment;

import java.util.Scanner;

public class BookAllocationProblem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i <t; i++) {
			
			int n = sc.nextInt();
			int nos= sc.nextInt();
			
			int[] arr = new int[n];
			for (int j = 0; j < arr.length; j++) {
				arr[j]= sc.nextInt();
			}
			System.out.println(BookAllocation(arr, nos));
			
		}
	}

	public static int BookAllocation(int[] arr, int nos) {
		int sum =0;
		for (int i = 0; i < arr.length; i++) {
			sum = sum+arr[i];
		}
		int low=0;
		int high=sum;
		//System.out.println(high);
		int ans=0;
		while (low<= high) {
			int mid= (low+ high)/2;
			
			if (isItPossible(arr, nos, mid)) {
				ans= mid;
				high = mid-1;
			}else {
				low= mid+1;
			}
		}
		return ans;
	}

	public static boolean isItPossible(int[] arr, int nos, int mid) {
		
		int stu=1;
		int readpage=0;
		
		for (int i = 0; i < arr.length; ) {
			if (readpage+arr[i]<=mid) {
				readpage= readpage+arr[i];
				i++;
			}else {
				stu++;
				readpage=0;
			}
			
			if (stu>nos) {
				return false;
			}
		}
		return true;
	}

}

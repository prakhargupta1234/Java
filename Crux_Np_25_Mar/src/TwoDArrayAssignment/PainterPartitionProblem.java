package TwoDArrayAssignment;

import java.util.Scanner;

public class PainterPartitionProblem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int painter = sc.nextInt();
		int board = sc.nextInt();
		// int n = sc.nextInt();//length of each board
		int[] arr = new int[board];

		for (int i = 0; i < board; i++) {
			arr[i] = sc.nextInt();
		}
		System.out.println(PainterPartition(painter, board, arr));

	}

	public static int PainterPartition(int painter, int board, int[] arr) {

		int sum = 0;
		for (int i = 0; i < arr.length; i++) {
			sum = sum + arr[i];
		}
		int ans=0;
		int low=0;
		int high =sum;
		
		while (low<=high) {
			int mid= (low+high)/2;
			if (IsitPaint(arr, painter, mid)) {
				ans = mid;
				high = mid-1;
			}else {
				low= mid+1;
			}
			
		}
		
		return ans;
		
	}

	
	private static boolean IsitPaint(int[] arr, int painter, int mid) {
		int paint=1;
		int area =0;
		
		for (int i = 0; i < arr.length;) {
			if (arr[i]+area<= mid) {
				area= area+ arr[i];
				i++;
			}else {
				paint++;
				area=0;
			}
			
			if (painter<paint) {
				return false;
			}
		}
		
		return true;
	}

//	public static int BookAllocation(int[] arr, int nos) {
//		int sum =0;
//		for (int i = 0; i < arr.length; i++) {
//			sum = sum+arr[i];
//		}
//		int low=0;
//		int high=sum;
//		//System.out.println(high);
//		int ans=0;
//		while (low<= high) {
//			int mid= (low+ high)/2;
//			
//			if (isItPossible(arr, nos, mid)) {
//				ans= mid;
//				high = mid-1;
//			}else {
//				low= mid+1;
//			}
//		}
//		return ans;
//	}
//
//	public static boolean isItPossible(int[] arr, int nos, int mid) {
//		
//		int stu=1;
//		int readpage=0;
//		
//		for (int i = 0; i < arr.length; ) {
//			if (readpage+arr[i]<=mid) {
//				readpage= readpage+arr[i];
//				i++;
//			}else {
//				stu++;
//				readpage=0;
//			}
//			
//			if (stu>nos) {
//				return false;
//			}
//		}
//		return true;
//	}
	
	
}

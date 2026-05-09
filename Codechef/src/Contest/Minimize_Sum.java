package Contest;

import java.util.*;
import java.util.Scanner;

public class Minimize_Sum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			int m = sc.nextInt();
			int[] arr = new int[n];
			for (int j = 0; j < arr.length; j++) {
				arr[j] = sc.nextInt();
			
			}

			System.out.println(Minimize_Sum(n, m, arr));
		}
	}

	private static long Minimize_Sum(int n, int m, int[] arr) {

		long sum=0;
		for (int i = 0; i < arr.length; i++) {
			sum= sum+arr[i];
		}
		
		long [] del= new long[m];
		for (int i = 0; i < arr.length; i++) {
			
			int x= arr[i];
			if (x>0) {
				
				int s= m-x;
				del[s] = del[s] + (m);
			}
		}
		
		long ssum=sum;
		long ans=sum;
		
		for (int i = 1; i  <m; i++) {
			ssum= ssum+n;
			ssum= ssum-del[i];
			if (ssum<ans) {
				ans= ssum;
			}
		}
		
		return ans;
		
		

	}

}


//PriorityQueue<Integer> q= new PriorityQueue<Integer>((a,b)->b-a);
//for (int i = 0; i < arr.length; i++) {
//	q.add(arr[i]);
//}
//
//for (int i = 0; i <m; i++) {
//	if (q.isEmpty()) {
//		break;
//	}
//	int max= q.poll();
//	int ele= (max+1)%m;
//	q.add(ele);
//}
//
//int sum=0;
//while (!q.isEmpty()) {
//	sum= sum+q.poll();
//}
//
//return sum;
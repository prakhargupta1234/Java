package TwoDArrayAssignment;

import java.util.Arrays;
import java.util.Scanner;

public class Murthal_Parantha {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int paratha = sc.nextInt();
		int n = sc.nextInt();
		 int[] arr= new int[n];
		  for (int i = 0; i < arr.length; i++) {
			arr[i]= sc.nextInt();
		}
		 
		  System.out.println(Murthal_Parantha(paratha, arr));
		  
		  
	}

	public  static int  Murthal_Parantha(int paratha, int[] arr) {
		Arrays.sort(arr);
		int n = arr.length;
		int sum =0;
//		for (int i = 0; i < arr.length; i++) {
//			sum = sum + arr[i];
//		}
		int l=0;
		 int h=arr[n - 1] * (paratha * (paratha + 1)) / 2;
		 int ans=h;
		 while (l<=h) {
			int mid= (l+h)/2;
			//System.out.println(mid);
			if (isitPossible(arr, paratha, mid)) {
				ans= mid;
			//	System.out.println(ans);
				h= mid-1;
				
			}else {
				l= mid+1;
			}
		}
		 
		 return ans;
	}

	public static boolean isitPossible(int[] arr, int paratha, int mid) {
		
		int p=0;
		
		for (int i = 0; i < arr.length; i++) {
			int t= arr[i];
			int c=2;
			
			if (t<=mid) {
				p++;
				if (p>=paratha) {
					return true;
				}
			}else {
				continue;
			}
			
			while ((t+arr[i]*c )<=mid) {
				t=t+arr[i]*c;
				p++;
				c++;
			}
			if (p>=paratha) {
				return true;
			}
		}
		return false;
	}

}

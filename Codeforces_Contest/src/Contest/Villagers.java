package Contest;

import java.util.Arrays;

import java.util.*;

public class Villagers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int t= sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			 long [] arr= new long[n];
			 
			 for (int j = 0; j < arr.length; j++) {
				arr[j]= sc.nextLong();
			}
			 
			 System.out.println(Villagers(arr));
		}
		
	}

	private static long  Villagers(long[] arr) {
		long ans=0;
		Arrays.sort(arr);
		int n = arr.length;
		
		int x=0;
		if (n%2==0) {
			x=1;
		}
		
		while (x<n) {
			ans= ans+ arr[x];
			x+=2;
		}
		
		
		return ans;
	}

}

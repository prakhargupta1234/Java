package Contest;

import java.util.Scanner;

public class Incremental_Subarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int t= sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			int m = sc.nextInt();
			int[] arr= new int[m];
			for (int j = 0; j < arr.length; j++) {
				arr[j]= sc.nextInt();
			}
			
			System.out.println(Incremental_Subarray(n , m ,arr));
		}
	}

	private static int  Incremental_Subarray(int n, int m, int[] arr) {
		boolean inc= true;
		for (int i = 0; i < arr.length-1; i++) {
			if (arr[i+1]- arr[i]!=1) {
				inc = false;
			}
		}
		
		int c=0;
		if (inc) {
			c= n-(arr[m-1])+1;
		}else {
			
			c=1;
		}
		
		return c;
	}
	

}

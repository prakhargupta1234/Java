package Contest;

import java.util.Scanner;

public class Cut_the_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc= new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			int[] arr= new int[n];
			for (int j = 0; j < arr.length; j++) {
				arr[j]= sc.nextInt();
			}
			
			Cut_the_Array(arr);
			
		}
	}

	private static void Cut_the_Array(int[] arr) {
		
		long[] sum = new long[arr.length+1];
		
		for (int i = 0; i < arr.length; i++) {
			sum[i+1]= sum[i]+arr[i];
		}
		boolean find=false;
		for (int l = 1; l < arr.length&& find!=true; l++) {
			for (int r = l+1; r < arr.length; r++) {
				 int first = (int)((sum[l] % 3 + 3) % 3);
	                int sec   = (int)(((sum[r] - sum[l]) % 3 + 3) % 3);
	                int third = (int)(((sum[arr.length] - sum[r]) % 3 + 3) % 3);

				
				if (first==sec&& sec==third|| ( first!=sec &&sec!=third&& third!= first)) {
					System.out.println(l+" "+r);
					find=true;
					break;
				}
			}
		}
		
		if (!find) {
			System.out.println(0+" "+0);
			
		}
	}
	

}

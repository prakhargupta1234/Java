package Contest;

import java.util.Scanner;

public class MEX_rose {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int  t= sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			int k= sc.nextInt();
			int[] arr= new int[n];
			for (int j = 0; j < arr.length; j++) {
				arr[j]= sc.nextInt();
			}
			
			System.out.println(MEX_rose(n, k ,arr));
		}
		
		
	}

	private static int MEX_rose(int n, int k, int[] arr) {
		int[] freq= new int[n+1];
		for (int i = 0; i < arr.length; i++) {
			if (arr[i]<=n) {
				freq[arr[i]]++;
			}
		}
		
		int c=0;
		for (int i = 0; i < k; i++) {
			if (freq[i]==0) {
				c++;
			}
		}
		int kc=0;
		if (k<=n) {
			kc= freq[k];

		}
		
		return Math.max(c, kc);
	}

}

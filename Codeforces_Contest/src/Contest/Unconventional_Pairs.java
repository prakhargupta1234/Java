package Contest;

import java.util.Arrays;
import java.util.Scanner;

public class Unconventional_Pairs {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int t= sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			int[]arr= new int[n];
			for (int j = 0; j < arr.length; j++) {
				arr[j]=sc.nextInt();
			}
			
			System.out.println(Unconventional_Pairs(arr));
		}

	}

	private static int  Unconventional_Pairs(int[] arr) {
		Arrays.sort(arr);
		int gap=Integer.MIN_VALUE;
		for (int i = 0; i < arr.length; i+=2) {
			int n= Math.abs(arr[i]-arr[i+1]);
			if (n>gap) {
				gap=n;
			}
		}
		
		return gap;
	}


}

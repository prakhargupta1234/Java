package Contest;

import java.util.Scanner;

public class Passing_Grade {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int t= sc.nextInt();
		for (int i = 0; i <t; i++) {
			int n= sc.nextInt();
			int[] arr= new int[n];
			for (int j = 0; j < arr.length; j++) {
				arr[j]= sc.nextInt();
			
			}
			
			System.out.println(Passing_Grade(n,arr));
			
		}
	}

	private static int  Passing_Grade(int n, int[] arr) {
		int idx= arr[0];
		int c=1;
		for (int i = 1; i < arr.length; i++) {
			if (arr[i]>=idx) {
				c++;
			}
		}
		return c;
		
	}

}

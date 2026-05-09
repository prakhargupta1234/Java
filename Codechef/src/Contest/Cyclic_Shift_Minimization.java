package Contest;

import java.util.Scanner;

public class Cyclic_Shift_Minimization {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc= new Scanner(System.in);
		int t= sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			
			Cyclic_Shift_Minimization(n);
		}
	}

	private static void Cyclic_Shift_Minimization(int n) {
		int[] arr= new int[n];
		if (n==1) {
			
			arr[0]=1;
			
		}else if (n==2) {
			arr[0]=2;
			arr[1]=0;
		}else {
			for (int i = 0; i < arr.length; i++) {
				
				arr[i]= i+1;
			}
			int x= arr[0];
			for (int i = 0; i < arr.length-1; i++) {
				arr[i]= arr[i+1];
			}
			arr[n-1]= x;
			
			if (n%2==0) {
				
				int st= arr[arr.length-1];
				arr[arr.length-1]= arr[arr.length-2];
				arr[arr.length-2]= st;
			}
		}
		
		//Display(arr);
	}

	private static void Display(int[] arr) {
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i]+" ");
		}
		System.out.println();
	}

}

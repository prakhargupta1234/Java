package Context;

import java.util.Scanner;

public class Sieve_of_Erato67henes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int t= sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n= sc.nextInt();
			int[] arr= new int[n];
			for (int j = 0; j < arr.length; j++) {
				arr[j]= sc.nextInt();
			}
			
			if(Sieve_of_Erato67henes(n, arr)) {
				System.out.println("Yes");
			}else {
				System.out.println("No");
			}
		}
	}

	private static boolean Sieve_of_Erato67henes(int n, int[] arr) {
		for(int i=0;i<n;i++) {
			if(arr[i]%67==0) {
				return true;
			}
		}
		return false;
	}

}

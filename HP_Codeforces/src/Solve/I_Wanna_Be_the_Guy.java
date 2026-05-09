package Solve;

import java.util.Scanner;

public class I_Wanna_Be_the_Guy {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int a= sc.nextInt();
		int arr1[]= new int[a];
		for (int i = 0; i < arr1.length; i++) {
			arr1[i]= sc.nextInt();
		}
		int b= sc.nextInt();
		int[] arr2= new int[b];
		for (int i = 0; i < arr2.length; i++) {
			arr2[i]= sc.nextInt();
		}
		if(I_Wanna_Be_the_Guy(n,arr1, arr2)) {
			System.out.println("I become the guy.");
		}else {
			System.out.println("Oh, my keyboard!");
		}
		
		

	}

	private static boolean I_Wanna_Be_the_Guy(int n ,int[] arr1, int[] arr2) {
		boolean [] ans= new boolean[n+1];
		for(int i=0;i<arr1.length;i++) {
			ans[arr1[i]]=true;
		}
		
		for (int i = 0; i < arr2.length; i++) {
			ans[arr2[i]]= true;
		}
		
		for(int i=1;i<ans.length;i++) {
			if(ans[i]==false) {
				return false;
			}
		}
		return true;
	}

}

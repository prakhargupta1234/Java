package Array_Assignment1;

import java.util.Scanner;

public class HowManyQuestions {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int max =0;
		int[] arr = new int[n];
		for (int i = 0; i < n; i++) {
			int a= sc.nextInt();
			int b = sc.nextInt();
			int c= sc.nextInt();
			max=  max+questions(a, b, c);
			
		}
		
		System.out.println(max);
		

	}

	public static int questions(int a,int b , int c) {
		if (a+b+c>=2) {
			return 1;
		}
		return 0;
	}

}

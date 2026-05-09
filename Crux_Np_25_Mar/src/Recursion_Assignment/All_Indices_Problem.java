package Recursion_Assignment;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class All_Indices_Problem {
static List<Integer> ll = new ArrayList<Integer>();
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr= new int[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i]= sc.nextInt();
		}
		
		int m = sc.nextInt();
		All_Indices_Problem(n , arr, m);
		for (int i = 0; i < ll.size(); i++) {
			System.out.print(ll.get(i)+" ");
		}
		
	}

	private static void All_Indices_Problem(int n, int[] arr, int m) {
		for (int i = 0; i < arr.length; i++) {
			if (arr[i]== m) {
				ll.add(i);
			}
		}
		
	}

}

package Recursion_Assignment;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Subset_problem_Recursion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		int t = sc.nextInt();

		Subset_problem_Recursion(arr, n, t);

	}

	static List<String> ll = new ArrayList<String>();

	private static void Subset_problem_Recursion(int[] arr, int n, int t) {
		// TODO Auto-generated method stub

		for (int i = 0; i < (1 << n); i++) {
			Pattern(i, arr, t);
		}
		
		for (int i = 0; i <ll.size(); i++) {
			System.out.print(ll.get(i)+" ");
		}
		System.out.println();
		System.out.println(ll.size());
	}

	public static void Pattern(int i, int[] arr, int t) {

		int idx = 0;
		String ans = "";
		int sum = 0;
		while (i > 0) {
			if ((i & 1) != 0) {
				sum = sum + arr[idx];
				ans = ans + arr[idx]+" ";
			}
			idx++;
			i = i >> 1;

		}
		if (sum == t) {
			ll.add(ans.trim());
		}

	}
}

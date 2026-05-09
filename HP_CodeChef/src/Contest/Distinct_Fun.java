package Contest;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Distinct_Fun {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			int[] arr = new int[n];
			for (int j = 0; j < arr.length; j++) {
				arr[j] = sc.nextInt();
			}
			System.out.println(Distinct_Fun(arr, n));
		}
	}

	private static int  Distinct_Fun(int[] arr, int n) {
		if (arr.length<2) {
			return 0;
		}
		
		Set<Integer> set = new HashSet<Integer>();
		int c=0;
		set.add(arr[n-1]);
		for (int i = n-2; i >=0; i--) {
			if (set.contains(arr[i])) {
				c++;
				set.clear();
			}
			set.add(arr[i]);
		}
		
		return c;
	}

}

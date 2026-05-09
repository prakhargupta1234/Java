package Contest;

import java.util.Arrays;
import java.util.*;

public class Redstone {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc= new Scanner(System.in);
		int t= sc.nextInt();
		for (int i = 0; i <t; i++) {
			int n = sc.nextInt();
			int[] arr= new int[n];
			for (int j = 0; j < arr.length; j++) {
				arr[j]= sc.nextInt();
			}
			if (Redstone(arr)) {
				System.out.println("YES");
			}else {
				System.out.println("NO");
			}
			
		}
	}

	private static boolean Redstone(int[] arr) {
		
		Arrays.sort(arr);
		
		for (int i = 1; i < arr.length; i++) {
			if (arr[i]== arr[i-1]) {
				return true;
			}
		}
		
		
		return false;
	}

}

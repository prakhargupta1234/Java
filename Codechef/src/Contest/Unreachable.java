package Contest;

import java.util.Scanner;

public class Unreachable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int t= sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			int[] arr= new int[n];
			for (int j = 0; j < arr.length; j++) {
				arr[j]= sc.nextInt();
			}
			
			if (Unreachable(arr)) {
				System.out.println("Yes");
			}else {
				System.out.println("No");
			}
		}
	}

	private static boolean Unreachable(int[] arr) {
		boolean no= false;
		boolean ne= false;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i]==1) {
				if (i%2!=0) {
					no= true;
				}else {
					ne= true;
				}
			}
		}
		
		if (no&&ne) {
			return false;
		}else {
			return true;
		}
	}

}

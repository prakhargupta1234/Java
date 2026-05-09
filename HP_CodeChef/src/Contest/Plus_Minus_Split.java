package Contest;

import java.util.Scanner;

public class Plus_Minus_Split {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n= sc.nextInt();
			int arr[]= new int [n];
			for (int j = 0; j < arr.length; j++) {
				arr[j]= sc.nextInt();
			}
			
			if(Plus_Minus_Split(n, arr)) {
				System.out.println("Yes");
			}else {
				System.out.println("No");
			}
			
		}

	}

	private static boolean Plus_Minus_Split(int n, int[] arr) {
		if (n <= 2) {
	        return true;
	    }
	    for (int i = 2; i < n; i++) {
	        if (arr[i] != arr[1]) {
	            return false;
	        }
	    }
	    return true;
	}

}

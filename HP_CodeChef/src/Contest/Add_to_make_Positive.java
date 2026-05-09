package Contest;

import java.util.Scanner;

public class Add_to_make_Positive {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int  t= sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			int [] arr= new int[n];
			for (int j = 0; j < arr.length; j++) {
				arr[j]= sc.nextInt();
			}
			System.out.println(Add_to_make_Positive(n ,arr));
		}
		
	}

	private static int  Add_to_make_Positive(int n, int[] arr) {
		
		int sum =0;
		for (int i = 0; i < arr.length; i++) {
			sum+= arr[i];
		}
		
		if (sum >= 0) {
            return 0;
        }
		int abs= Math.abs(sum);
		
		return (abs+n-1)/n;
	}

}

package Solve;

import java.util.Arrays;
import java.util.Scanner;

public class To_My_Critics {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int [] arr= new int[3];
			for (int j = 0; j < arr.length; j++) {
				arr[j]= sc.nextInt();
			}
			
			Arrays.sort(arr);
			int sum = arr[2]+arr[1];
			if(sum>=10) {
				System.out.println("YES");
			}else {
				System.out.println("NO");
			}
		}

	}

}

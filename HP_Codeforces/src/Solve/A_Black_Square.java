package Solve;

import java.util.Scanner;

public class A_Black_Square {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int arr[] = new int[4];
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		String s = sc.next();

		int ans = 0;
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (ch == '1') {
				ans= ans+arr[0];
			} else if (ch == '2') {
				ans= ans+arr[1];
			} else if (ch == '3') {
				ans= ans+arr[2];
			} else if (ch == '4') {
				ans= ans+arr[3];
			}

		}
		System.out.println(ans);

	}

}

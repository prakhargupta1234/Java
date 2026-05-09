package Recursion_Backtracking;

import java.util.Scanner;

public class Vivek_Loves_Array_Game {
	  static long[] prefix;

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        int T = sc.nextInt();

	        while (T-- > 0) {
	            int n = sc.nextInt();
	            long[] arr = new long[n];

	            for (int i = 0; i < n; i++) {
	                arr[i] = sc.nextLong();
	            }

	            prefix = new long[n];
	            prefix[0] = arr[0];
	            for (int i = 1; i < n; i++) {
	                prefix[i] = prefix[i - 1] + arr[i];
	            }

	            System.out.println(solve(0, n - 1));
	        }
	    }

	    static int solve(int l, int r) {
	        if (l >= r) return 0;

	        int max = 0;

	        for (int i = l; i < r; i++) {
	            long leftSum = sum(l, i);
	            long rightSum = sum(i + 1, r);

	            if (leftSum == rightSum) {
	                int leftScore = solve(l, i);
	                int rightScore = solve(i + 1, r);
	                max = Math.max(max, 1 + Math.max(leftScore, rightScore));
	            }
	        }

	        return max;
	    }

	    static long sum(int l, int r) {
	        if (l == 0) return prefix[r];
	        return prefix[r] - prefix[l - 1];
	    }
	}
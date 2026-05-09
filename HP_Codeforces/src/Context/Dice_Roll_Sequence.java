package Context;

import java.util.Arrays;
import java.util.Scanner;

public class Dice_Roll_Sequence {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();

		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			int[] arr = new int[n];

			for (int j = 0; j < n; j++) {
				arr[j] = sc.nextInt();
			}

			System.out.println(Dice_Roll_Sequence(n, arr));
		}

	}

	private static int Dice_Roll_Sequence(int n, int[] arr) {
		int[] dp = new int[6];
        int value = (int) 1e9;

        for (int i = 0; i < 6; i++) {
            dp[i] = (arr[0] == i + 1 ? 0 : 1);
        }

        for (int i = 1; i < n; i++) {
            int[] next = new int[6];
            Arrays.fill(next, value);

            for (int j = 0; j < 6; j++) {
                int cost = (arr[i] == j + 1 ? 0 : 1);
                for (int k = 0; k < 6; k++) {
                    if (j != k && j + k != 5) {
                        next[j] = Math.min(next[j], dp[k] + cost);
                    }
                }
            }
            dp = next;
        }

        int min = value;
        for (int val : dp) {
            min = Math.min(min, val);
        }
        return min;
	}

}

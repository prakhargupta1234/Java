package Recursion_Backtracking;

import java.util.Scanner;

public class Subset_problem_Recursion {
    static int count = 0;
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int target = sc.nextInt();

        printSubsets(arr, 0, target, "", 0);

        System.out.println(sb.toString().trim());
        System.out.println(count);
    }

    static void printSubsets(int[] arr, int idx, int target, String subset, int sum) {
        if (idx == arr.length) {
            if (sum == target) {
                sb.append(subset.trim()).append("  ");
                count++;
            }
            return;
        }

        printSubsets(arr, idx + 1, target, subset + arr[idx] + " ", sum + arr[idx]);

        printSubsets(arr, idx + 1, target, subset, sum);
    }
}

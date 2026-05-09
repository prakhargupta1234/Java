package Lec8;

import java.util.Scanner;

public class day_at_beach {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        //int result = partitioning(arr, n);
        System.out.println("Max partitions: " + partitioning(arr, n));
    }

    public static int partitioning(int[] arr, int n) {
        int ans = 0;
        int maxSoFar = 0;
        
        for (int i = 0; i < n; ++i) {
            maxSoFar = Math.max(maxSoFar, arr[i]);

            if (maxSoFar == i) {
                ans++;
            }
        }

        return ans;
    }
}

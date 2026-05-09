package Context;

import java.util.Scanner;

public class Heapify_1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        for (int i = 0; i < t; i++) {
            int n = sc.nextInt();
            int[] arr = new int[n];

            for (int j = 0; j < n; j++) {
                arr[j] = sc.nextInt();
            }

            if (Heapify_1(n, arr)) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }

    private static boolean Heapify_1(int n, int[] arr) {
        for (int i = 0; i < n; i++) {
            int num = arr[i];
            int idx = i + 1;

            if (removeTwos(num) != removeTwos(idx)) {
                return false;
            }
        }
        return true;
    }

    private static int removeTwos(int n) {
        while (n % 2 == 0) {
            n /= 2;
        }
        return n;
    }
}

package Contest;

import java.util.Scanner;

public class MEX_Spectrum {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt();
        for (int k = 0; k < t; k++) {
            
            int n = sc.nextInt();
            long[] arr = new long[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextLong();
            }
            System.out.println(MEX_Spectrum(n, arr));
        }
    }

    private static String MEX_Spectrum(int n, long[] arr) {
        int[] freq = new int[n + 1];
        for (int i = 0; i < n; i++) {
            if (arr[i] <= n) {
                freq[(int) arr[i]]++;
            }
        }
        StringBuilder sb = new StringBuilder();
        int d = 0;
        for (int k = 0; k <= n; k++) {
            int miss = k - d;
            int ans = Math.max(freq[k], miss);
            sb.append(ans);
            if (k < n) {
                sb.append(" ");
            }
            if (k < n && freq[k] > 0) {
                d++;
            }
        }
        return sb.toString();
    }
}
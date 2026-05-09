package Context;

import java.util.Scanner;

public class Disturbing_Distribution {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        
        for (int k=0;k<t;k++) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            long sum = 0;
            
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
                sum += arr[i];
            }
            
            System.out.println(Disturbing_Distribution(n , arr, sum));
            
        }
        
    }

	private static long Disturbing_Distribution(int n, int[] arr, long sum) {
		long s = 0;
        
        for (int i = 0; i < n - 1; i++) {
            if (arr[i] == 1) {
                s++;
            }
        }
      
        long ans = (sum - s);
        return ans;
	}
}
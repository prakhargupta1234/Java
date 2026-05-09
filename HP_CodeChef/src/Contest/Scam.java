package Contest;

import java.util.Scanner;

public class Scam {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			int x = sc.nextInt();
			int[] arr = new int[n];
			for (int j = 0; j < arr.length; j++) {
				arr[j] = sc.nextInt();
			}
			if (Scam(n, x, arr)) {
				System.out.println("Yes");
			} else {
				System.out.println("No");
			}
		}

	}

	private static boolean Scam(int n, int x, int[] arr) {
        int[] freq = new int[101];
        int c = 0;

        for (int val : arr) {
            if (val != -1) {
                freq[val]++;
                c++;
            }
        }

        if (freq[x] == 0) return false;

        for (int y = 1; y <= 100; y++) {
            if (y == x || freq[y] == 0) continue;

            int buffer = 0;
            int maxOther = 0;

            for (int z = 1; z <= 100; z++) {
                if (z != x && z != y && freq[z] > 0) {
                    buffer += Math.min(freq[z], freq[x] - 1);
                    if (freq[z] > maxOther) {
                        maxOther = freq[z];
                    }
                }
            }

            int startY = c - freq[y];
            int vx = 0;
            int vy = 0;
            int sl  = 0;

            for (int val : arr) {
                if (val != -1) {
                    sl++;
                } else {
                    if (sl <= freq[x] + buffer) {
                        vx++;
                    } else if (sl > startY) {
                        int curY = sl - startY;
                        if (curY > freq[x] && curY > maxOther) {
                            vy++;
                        }
                    }
                }
            }

            if (freq[x]  + vx <= freq[y] + vy) {
                return false;
            }
        }

        return true;
    }
}
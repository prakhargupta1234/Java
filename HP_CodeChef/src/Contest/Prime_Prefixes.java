package Contest;

import java.util.*;

public class Prime_Prefixes {

	static boolean[] isPrime;

    // Sieve to find primes up to 10,000 (max possible sum for N=5000)
    static void sieve(int max) {
        isPrime = new boolean[max + 1];
        Arrays.fill(isPrime, true);
        isPrime[0] = isPrime[1] = false;
        for (int p = 2; p * p <= max; p++) {
            if (isPrime[p]) {
                for (int i = p * p; i <= max; i += p) isPrime[i] = false;
            }
        }
    }

    // State class to track Max Primes and Min Swaps simultaneously
    static class State {
        int maxP;
        long minS;
        State(int maxP, long minS) {
            this.maxP = maxP;
            this.minS = minS;
        }
    }

    public static void main(String[] args) throws IOException {
        sieve(10005);
        // Fast I/O is recommended for sum of N = 5000
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int T = sc.nextInt();

        while (T-- > 0) {
            int N = sc.nextInt();
            List<Integer> pos1 = new ArrayList<>();
            List<Integer> pos2 = new ArrayList<>();
            
            for (int i = 0; i < N; i++) {
                if (sc.nextInt() == 1) pos1.add(i);
                else pos2.add(i);
            }

            int c1 = pos1.size();
            int c2 = pos2.size();

            // Pre-calculating how many 2s were originally to the left of each 1
            int[] twosBeforeOne = new int[c1];
            for (int i = 0; i < c1; i++) {
                int count = 0;
                for (int p2 : pos2) if (p2 < pos1.get(i)) count++;
                twosBeforeOne[i] = count;
            }

            // Pre-calculating how many 1s were originally to the left of each 2
            int[] onesBeforeTwo = new int[c2];
            for (int j = 0; j < c2; j++) {
                int count = 0;
                for (int p1 : pos1) if (p1 < pos2.get(j)) count++;
                onesBeforeTwo[j] = count;
            }

            // DP Table: dp[ones_used][twos_used]
            State[][] dp = new State[c1 + 1][c2 + 1];
            for (int i = 0; i <= c1; i++) {
                for (int j = 0; j <= c2; j++) {
                    dp[i][j] = new State(-1, Long.MAX_VALUE);
                }
            }

            dp[0][0] = new State(0, 0);

            for (int i = 0; i <= c1; i++) {
                for (int j = 0; j <= c2; j++) {
                    if (dp[i][j].maxP == -1) continue;

                    int currentSum = i + (j * 2);

                    // Decision 1: Place a 1
                    if (i < c1) {
                        int cost = Math.max(0, twosBeforeOne[i] - j);
                        update(dp, i + 1, j, dp[i][j], currentSum + 1, cost);
                    }

                    // Decision 2: Place a 2
                    if (j < c2) {
                        int cost = Math.max(0, onesBeforeTwo[j] - i);
                        update(dp, i, j + 1, dp[i][j], currentSum + 2, cost);
                    }
                }
            }
            // Final Output for the test case
            System.out.println(dp[c1][c2].minS);
        }
    }

    static void update(State[][] dp, int ni, int nj, State curr, int nSum, int cost) {
        int nMaxP = curr.maxP + (isPrime[nSum] ? 1 : 0);
        long nMinS = curr.minS + cost;

        if (nMaxP > dp[ni][nj].maxP) {
            dp[ni][nj].maxP = nMaxP;
            dp[ni][nj].minS = nMinS;
        } else if (nMaxP == dp[ni][nj].maxP) {
            dp[ni][nj].minS = Math.min(dp[ni][nj].minS, nMinS);
        }
    }
}
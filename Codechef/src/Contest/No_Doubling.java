package Contest;
import java.util.*;

public class No_Doubling {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            long[] a = new long[n];
            for (int i = 0; i < n; i++) a[i] = sc.nextLong();
            f(n, a);
        }
    }

    public static void f(int n, long[] a) {
        TreeMap<Long, Integer> m = new TreeMap<>();
        for (long x : a) m.put(x, m.getOrDefault(x, 0) + 1);
        List<Long> r = new ArrayList<>();
        long s = 0;
        while (r.size() < n) {
            long k = m.lastKey(), x;
            if (k != s || m.size() == 1) x = k;
            else x = m.headMap(k, false).lastKey();
            r.add(x);
            if (m.get(x) == 1) m.remove(x);
            else m.put(x, m.get(x) - 1);
            s += x;
        }
        for (int i = 0; i < n; i++) {
            System.out.print(r.get(i));
            if (i < n - 1) System.out.print(" ");
        }
        System.out.println();
    }
}

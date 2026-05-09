package Contest;

import java.util.Scanner;

public class Odd_Strings {

	static class BIT {
        int n;
        long[] c, s;

        BIT(int n) {
            this.n = n;
            c = new long[n + 1];
            s = new long[n + 1];
        }

        void update(int i, int v, int off) {
            int x = i + off;
            while (x <= n) {
                c[x] += v;
                s[x] += (long) v * i;
                x += x & -x;
            }
        }

        long[] query(int i, int off) {
            int x = Math.min(i + off, n);
            x = Math.max(x, 0);
            long rc = 0, rs = 0;
            while (x > 0) {
                rc += c[x];
                rs += s[x];
                x -= x & -x;
            }
            return new long[]{rc, rs};
        }

        void clear(int i, int off) {
            int x = i + off;
            while (x <= n && (c[x] != 0 || s[x] != 0)) {
                c[x] = 0;
                s[x] = 0;
                x += x & -x;
            }
        }
    }

    public static void main(String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int t = sc.nextInt();
        BIT fe = new BIT(400010);
        BIT fo = new BIT(400010);
        int[] hist = new int[200005];
        StringBuilder out = new StringBuilder();
        for (int k = 0; k < t; k++) {
            int n = sc.nextInt();
            long p = sc.nextLong();
            out.append(Odd_Strings(n, p, fe, fo, hist)).append("\n");
        }
        System.out.print(out);
    }

    private static String Odd_Strings(int n, long k, BIT fe, BIT fo, int[] hist) {
        int off = n + 2;
        int cp = 0;
        int hc = 0;
        fe.update(0, 1, off);
        hist[hc++] = 0;
        StringBuilder res = new StringBuilder();
        boolean ok = true;
        for (int i = 1; i <= n; i++) {
            int p1 = cp + 1;
            long a1 = getA(i, p1, fe, fo, off);
            long mn1 = getB(i, p1, fe, fo, off, n, false);
            long mx1 = getB(i, p1, fe, fo, off, n, true);
            if (k >= a1 && k - a1 >= mn1 && k - a1 <= mx1) {
                res.append('1');
                cp = p1;
                k -= a1;
            } else {
                int p0 = cp - 1;
                long a0 = getA(i, p0, fe, fo, off);
                long mn0 = getB(i, p0, fe, fo, off, n, false);
                long mx0 = getB(i, p0, fe, fo, off, n, true);
                if (k >= a0 && k - a0 >= mn0 && k - a0 <= mx0) {
                    res.append('0');
                    cp = p0;
                    k -= a0;
                } else {
                    ok = false;
                    break;
                }
            }
            if (i % 2 == 0) fe.update(cp, 1, off);
            else fo.update(cp, 1, off);
            hist[hc++] = cp;
        }
        for (int j = 0; j < hc; j++) {
            fe.clear(hist[j], off);
            fo.clear(hist[j], off);
        }
        return (ok && k == 0) ? res.toString() : "-1";
    }

    static long getA(int i, int p, BIT fe, BIT fo, int off) {
        return (i % 2 != 0) ? fe.query(p - 1, off)[0] : fo.query(p - 1, off)[0];
    }

    static long getB(int i, int p, BIT fe, BIT fo, int off, int n, boolean mx) {
        int l = n - i;
        if (l <= 0) return 0;
        long f = mx ? ((long) (l / 2 + 1) * ((l + 1) / 2)) : 0;
        int mo = (l + 1) / 2;
        int me = l / 2;
        long c = 0;
        if (i % 2 == 0) {
            c += sRS(mo, p + (mx ? 1 : -1), fe, off, mx);
            c += sRS(me, p + (mx ? 2 : -2), fo, off, mx);
        } else {
            c += sRS(mo, p + (mx ? 1 : -1), fo, off, mx);
            c += sRS(me, p + (mx ? 2 : -2), fe, off, mx);
        }
        return f + c;
    }

    static long sRS(int m, int sp, BIT f, int off, boolean mx) {
        if (m <= 0) return 0;
        if (mx) {
            long[] b = f.query(sp - 1, off);
            long[] t = f.query(sp + 2 * m - 3, off);
            return b[0] * m + ((t[0] - b[0]) * (sp + 2L * m - 1) - (t[1] - b[1])) / 2;
        } else {
            long[] fa = f.query(sp - 2 * m + 1, off);
            long[] ne = f.query(sp - 1, off);
            return fa[0] * m + ((ne[0] - fa[0]) * (sp + 1L) - (ne[1] - fa[1])) / 2;
        }
    }
}
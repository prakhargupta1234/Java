package Contest;

import java.util.*;

public class Incremental_Path {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            String s = sc.next();
            long[] arr = new long[m];
            for (int j = 0; j < m; j++) {
                arr[j] = sc.nextLong();
            }

            List<Long> ans = incrementalPath(n, m, s, arr);

           
            System.out.println(ans.size());
            for (Long l : ans) {
                System.out.print(l + " ");
            }
            System.out.println();
        }

        sc.close();
    }


    public static List<Long> incrementalPath(int n, int m, String s, long[] arr) {
        TreeSet<Long> bl = new TreeSet<>();
        for (long x : arr) {
            bl.add(x);
        }

        List<Long> col = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            long pos = 1;

            for (int j = 0; j <= i; j++) {
                char cmd = s.charAt(j);
                if (cmd == 'A') {
                    pos++;
                } else {
                    while (bl.contains(pos)) {
                        pos++;
                    }
                }
            }

            col.add(pos); 
        }

       
        bl.addAll(col);

        return new ArrayList<>(bl);
    }
}

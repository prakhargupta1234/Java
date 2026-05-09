package Contest;


import java.util.*;

public class Subarray_Maximums {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int  t= sc.nextInt();
		for (int k = 0; k < t; k++) {
			int n = sc.nextInt();
			String s= sc.next();
			if (s.charAt(0) != '1' || s.charAt(s.length() - 1) != '1') {
                System.out.println(-1);
                continue;
            }

            List<Integer> p = new ArrayList<>(n);
            int prev = 0;

            for (int i = 1; i <= n; i++) {
                if (s.charAt(i - 1) == '1') {
                    for (int x = i; x > prev; x--) {
                        p.add(x);
                    }
                    prev = i;
                }
            }

            for (int j = 0; j < n; j++) {
                if (j > 0) System.out.print(" ");
                System.out.print(p.get(j));
            }
            System.out.println();
        }
        sc.close();
    }
}
package Contest;

import java.util.Scanner;

public class Add_1_or_3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int  t= sc.nextInt();
		for (int i = 0; i < t; i++) {
			long  n= sc.nextLong();
			long m = sc.nextLong();
			Add_1_or_3(n , m);
		}
		

	}

	private static void Add_1_or_3(long n, long m) {
		
		if (m>= n && m <= 3 * n && (m - n) % 2 == 0) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
	}

}

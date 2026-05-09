package Contest;

import java.util.Scanner;

public class Mirror_Jump {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int t =sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			int k = sc.nextInt();
			
			
			if (k==n) {
				System.out.println(0);
			}else if (k==1) {
				System.out.println(1);
			}else {
				System.out.println(Math.min(k, n-k));
			}
		}
	}

}

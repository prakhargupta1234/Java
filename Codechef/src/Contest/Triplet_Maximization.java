package Contest;

import java.util.Scanner;

public class Triplet_Maximization {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc= new Scanner(System.in);
		int t= sc.nextInt();
		for (int i = 0; i < t; i++) {
			int x= sc.nextInt();
			int y= sc.nextInt();
			
			int total= x+y;
			int f= total/3;
			int ans = Math.min(f, y) * 2 + (f - Math.min(f, y));
			System.out.println(ans);
		}
	}

}

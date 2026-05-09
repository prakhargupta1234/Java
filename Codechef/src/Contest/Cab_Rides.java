package Contest;

import java.util.Scanner;

public class Cab_Rides {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			System.out.println(Cab_Rides(n));
		}
	}

	private static int Cab_Rides(int n) {
		if ( n==1) {
			return 200;
		}
		int x = n % 4;
		int y = n / 4;
		int ans = 0;
		ans = y * 400;

		ans = ans + (x*100);

		return ans;
	}

}

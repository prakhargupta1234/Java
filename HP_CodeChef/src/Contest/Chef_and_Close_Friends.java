package Contest;

import java.util.Scanner;

public class Chef_and_Close_Friends {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int t= sc.nextInt();
		for (int i = 0; i < t; i++) {
			int x= sc.nextInt();
			int y= sc.nextInt();
			int z= sc.nextInt();
			System.out.println(Chef_and_Close_Friends(x,y,z));
		}
	}

	private static int  Chef_and_Close_Friends(int x, int y, int z) {
		int ans= Math.min(y, z);
		return 2*ans;
	}

}

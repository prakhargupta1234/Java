package Context;

import java.util.Scanner;

public class Shizuku_Hoshikawa_and_Farm_Legs {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int t= sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			System.out.println(Shizuku_Hoshikawa_and_Farm_Legs(n));
		}
	}

	private static int Shizuku_Hoshikawa_and_Farm_Legs(int n) {
		if(n%2!= 0) {
			return 0;
		}
		return (n/4)+1;
		
		
	}

}



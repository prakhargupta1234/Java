package Contest;

import java.util.Scanner;

public class Gladiator_Fighting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int t= sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			int min= n-2;
			int max=((n-1)*(n-2))/2;
			System.out.println(min+" "+max);
		}
	}

}

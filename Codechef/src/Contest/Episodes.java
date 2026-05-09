package Contest;

import java.util.Iterator;
import java.util.Scanner;

public class Episodes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc= new Scanner(System.in);
		int t= sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n= sc.nextInt();
			int k = sc.nextInt();
			int n1= (n*k)/60;
			int n2= (n*k)%60;
			System.out.println(n1+" "+n2);
		}
	}

}

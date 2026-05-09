package Contest;

import java.util.Scanner;

public class Sublime_Sequence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=  new Scanner(System.in);
		int t= sc.nextInt();
		for (int i = 0; i < t; i++) {
			int x= sc.nextInt();
			int n = sc.nextInt();
			if (n%2==0) {
				System.out.println(0);
			}else {
				System.out.println(x);
			}
		}
	}

}

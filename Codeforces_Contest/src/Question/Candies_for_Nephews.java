package Question;

import java.util.Scanner;

public class Candies_for_Nephews {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i <t; i++) {
			int n = sc.nextInt();
			int x= n%3;
			if (x==0) {
				System.out.println(0);
			}else {
				System.out.println(3-x);
			}
		}
	}

}

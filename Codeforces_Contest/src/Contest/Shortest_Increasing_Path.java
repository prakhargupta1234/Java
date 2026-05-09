package Contest;

import java.util.Scanner;

public class Shortest_Increasing_Path {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc= new Scanner(System.in);
		int t= sc.nextInt();
		for (int i = 0; i < t; i++) {
			int x= sc.nextInt();
			int y= sc.nextInt();
			
			
			if (y>x) {
				System.out.println(2);
			}else if (y>=2&& x>=y+2) {
				System.out.println(3);
			}else 
			{
				System.out.println(-1);
			}
		}
	}

}

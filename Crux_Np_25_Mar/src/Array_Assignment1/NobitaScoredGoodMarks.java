package Array_Assignment1;

import java.util.Scanner;

public class NobitaScoredGoodMarks {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int c= sc.nextInt();//candies
			int n = sc.nextInt();//candidates person
			System.out.println(Candies(c, n));//mininum no of take and return candies 
		}
	}
	public static int Candies(int c, int n)
	{
		int x = c/n;  System.out.println(x);
		int y = x*n;System.out.println(y);
		int z = c-y; System.out.println(z);
		if (z>(n/2)) {
			return n-z;
		}
		else {
			return z;
		}
	}
	
//	public static int Candies(int c, int n)
//	{
//		int x = c/n;
//		int y = n-x;
//        return Math.min(x,y);
//	}

}

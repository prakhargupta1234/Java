package TwoDArrayAssignment;

import java.util.Scanner;

public class FindSquareRoot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		long n = sc.nextLong();
		System.out.println(SquareRoot(n));

	}

	public  static long SquareRoot(long n) {
	
		long l=1;
		long h=n;
		long ans =0;
		while (l<=h) {
			long mid= (h+l)/2;
			if (mid*mid<=n) {
				ans= mid;
				l=mid+1;
			}else {
				h= mid-1;
			}
		}
		return ans;
	}

}

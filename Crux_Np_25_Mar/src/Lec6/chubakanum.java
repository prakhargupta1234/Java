package Lec6;

import java.util.Scanner;

public class chubakanum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		long n = sc.nextLong();
		System.out.println(chubaka(n));
		
	}
	public static long chubaka(long n) {	
	long sum =0;
	long mul =1;
	 while(n>9) {
		 Long rem =n %10;
		 if(rem>=5) {
			 rem = 9-rem;
		 }
		 sum = sum +rem *mul;
		 mul = mul *10;
		 n =n/10;
	 }
	 if(n<=4 || n ==9) {
		 sum = sum +n *mul;
	 }else {
		 sum = sum +(9-n) * mul;
	 }
	 return sum;
	 }
}

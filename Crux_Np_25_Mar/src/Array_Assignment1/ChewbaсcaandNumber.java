package Array_Assignment1;

import java.util.Scanner;

public class ChewbaсcaandNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int n = sc.nextInt();
		System.out.println(ChewbaсcaandNumber(n));
	}

	public  static int  ChewbaсcaandNumber(int n) {
		int sum=0;
		int mul =1;
		while (n>9) {
			int rem = n%10;
			if (rem>=5) {
				rem = 9-rem; 
			}
			sum = sum + rem *mul;
		}
		
		if (n<=4|| n==9) {
			sum = sum +n;
		}else {
			sum = sum +(9-n);
		}
		
		return sum;
	}

}

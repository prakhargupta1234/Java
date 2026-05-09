package Lec6;

import java.util.Scanner;

public class any_to_Any {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int s = sc.nextInt();
		int d= sc.nextInt();
		int n = sc.nextInt();
		int mul =1;
		int sum =0;
		while(n>0) {
			int rem = n%10;
			sum = sum +rem *mul;
			mul = mul*s;
			n = n/10;
		}
		

        int result = 0;
        mul = 1;
        while (sum > 0) {
            int rem = sum % d;
            result += rem * mul;
            mul *= 10;
            sum /= d;
        }

		System.out.println(result);

	}

}

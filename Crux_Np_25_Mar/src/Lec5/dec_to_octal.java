package Lec5;

import java.util.Scanner;

public class dec_to_octal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int mul =1;
		int sum =0;
		while(n>0) {
			int rem = n%8;
			sum = sum +rem *mul;
			mul = mul*10;
			n = n/8;
		}
		System.out.println(sum);
	}
	}


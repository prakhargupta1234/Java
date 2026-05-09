package Lec5;

import java.util.Scanner;

public class practiceSum_of_odd_placed_and_even_placed_digits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int sum =0;
		int sum1=0;
		int i =1;
		while(n>0) {
			if(i%2==0) {
			int rem =n%10;
			sum = sum +rem;
			}
			else {
				int rem =n%10;
				sum1 = sum1 +rem;
			}
			i++;
			n =n/10;
			
		}
		System.out.println(sum1);
		System.out.println(sum);
	}

}

package Lec5;

import java.util.Scanner;

public class dec_to_hex {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int mul =1;
		int sum =0;
		while(n>0) {
			int rem = n%16;
			if(rem==10) {
				rem ='A';
			}
			if(rem==11) {
				rem ='B';
			}
			if(rem==12) {
				rem ='C';
			}
			if(rem==13) {
				rem ='D';
			}
			if(rem==14) {
				rem ='E';
			}
			if(rem==15) {
				rem ='F';
			}
			
			
			sum = sum +rem *mul;
			mul = mul*10;
			n = n/16;
		}
		System.out.println(sum);


	}

}

package Lec6;

import java.util.Scanner;

public class bostron_number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		number(n);

	}
	public static void number(int n) {
		int n1=n;
		int n2= n;
		int sum = 0; 
		int i =2;
		int s=0;
		while(n1>1) {
			if(n1%i==0) {
				if(i<10) {
					sum = sum +i;
				}else {
					  s = i;
			            while(s > 0) {
			                sum = sum + (s % 10);
			                s = s / 10;
			            }
				}
				
				n1= n1/i;
			}else {
				i++;
			}	
		}
		
		int digisum =0;
		
		while(n2>0) {
			int rem = n2%10;
			digisum = digisum + rem;
			n2 = n2/10;	
		}
		
		if(sum == digisum) {
			System.out.println(1);
		}else
		{
			System.out.println(0);
		}
	}

}

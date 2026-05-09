package Lec6;

import java.util.Scanner;

public class Odd_and_Even_back_in_Delhi {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc= new Scanner(System.in);
		int n = sc.nextInt();
	
		for (int i = 0; i < n; i++) {
			int carno= sc.nextInt();
			int evensum =0;
			int oddsum =0;
			int temp = carno;
			
			while(temp>0) {
				int rem = temp%10;
				
				if (rem%2==0) {
					evensum = evensum +rem;
				}
				else {
					oddsum = oddsum + rem;
				}
				
				temp = temp / 10;
				
				
			}
			
			if(evensum %4==0 || oddsum %3==0) {
				System.out.println("Yes");
			}
			else {
				System.out.println("No");
			}
		}
		

	}
	
	
	

}

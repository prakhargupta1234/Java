package Solve;

import java.util.Scanner;

public class Sereja_and_Dima {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int [] arr= new int[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i]= sc.nextInt();
		}
		
		int l=0;
		int r= n-1;
		int s=0;
		int  d=0;
		boolean turn= true;
		while (l<= r) {
			int p;
			if(arr[r]>arr[l]) {
				p= arr[r];
				r--;
			}else {
				p= arr[l];
				l++;
			}
			
			if (turn) {
				s+= p;
			}else {
				d+=p;
			}
			turn= !turn;
			
		}
		System.out.println(s+" "+d);
		

	}

}

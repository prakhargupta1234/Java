package Solve;

import java.util.*;

public class Sum_of_Round_Numbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i <t; i++) {
			int n = sc.nextInt();
			Sum_of_Round_Numbers(n);
		}
	}

	private static void Sum_of_Round_Numbers(int n) {
		List<Integer> ll = new ArrayList<Integer>();
		int  m=1;
		while(n>0) {
			int rem=n%10;
			if(rem!=0) {
				ll.add(rem*m);
			}
			m=m*10;
			n= n/10;
		}
		
		System.out.println(ll.size());
		for (Integer val : ll) {
			System.out.print(val+" ");
		}
		System.out.println();
	}

}

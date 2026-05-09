package Recursion_Assignment;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Recursion_Lexicographical_Order {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n = sc.nextInt();
		Lexicographical_Order(0, n);
		for (int i = 0; i < ll.size(); i++) {
			System.out.print(ll.get(i)+" ");
		}
		
	}
	static List<Integer> ll= new ArrayList<Integer>();
	public static void Lexicographical_Order(int curr, int n ) {
		if (curr>n) {
			return;
		}
		
		if (curr!=0) {
			//System.out.println();
			ll.add(curr);
		}
		
		int i=0;
		if (curr==0) {
			i=1;
		}
		
		for (; i<=9; i++) {
			Lexicographical_Order(curr*10+i, n);
		}
	}

}

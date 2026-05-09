package Solve;

import java.util.ArrayList;
import java.util.Scanner;

public class Team_Olympiad {

	public static void main(String[] args) {
		Scanner sc=  new Scanner(System.in);
		int n = sc.nextInt();
		int [] arr= new int[n];
		ArrayList<Integer> ll1= new ArrayList<Integer>();
		ArrayList<Integer> ll2= new ArrayList<Integer>();
		ArrayList<Integer> ll3= new ArrayList<Integer>();
		
		for (int i = 0; i < arr.length; i++) {
			arr[i]=sc.nextInt();
			if(arr[i]==1) {
				ll1.add(i+1);
			}else if(arr[i]== 2) {
				ll2.add(i+1);
			}else {
				ll3.add(i+1);
			}
		}
		
		int ans = Math.min(ll1.size(), Math.min(ll2.size(),ll3.size()));
		System.out.println(ans);
		for (int i = 0; i < ans; i++) {
			System.out.println(ll1.get(i)+" "+ ll2.get(i)+" "+ ll3.get(i));
		}
	}

}

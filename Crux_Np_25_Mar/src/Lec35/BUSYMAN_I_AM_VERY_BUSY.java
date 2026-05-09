package Lec35;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class BUSYMAN_I_AM_VERY_BUSY {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		Pair[] arr= new Pair[n];
		for (int i = 0; i < arr.length; i++) {
			int si= sc.nextInt();
			int ei= sc.nextInt();
			arr[i]=new Pair(si,ei);
		}
		
		Arrays.sort(arr,new Comparator<Pair>() {

			@Override
			public int compare(Pair o1, Pair o2) {
				// TODO Auto-generated method stub
				return o1.ei-o2.si;
			}
			
		});
		
		int activites=1;
		int end= arr[0].ei;
		for (int i = 0; i < arr.length; i++) {
			if (end<=arr[i].si) {
				end=arr[i].ei;
				activites++;
			}
		}
		
		System.out.println(activites);

	}

	static class Pair {
		int si;
		int ei;
		
		
		public Pair(int si, int ei) {
			// TODO Auto-generated constructor stub
			this.si = si;
			this.ei = ei;
		}
		
	}
}

package Lec14;

import java.util.Scanner;

public class FindingCBNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		printallSubstring("127");

	}
	
	
	public static void printallSubstring(String s) {
		int c=0;
		boolean[] visited= new boolean[s.length()];
		for (int len = 1; len <= s.length(); len++) {
			for (int j = len; j <= s.length(); j++) {
				int i=j-len;
				String s1= s.substring(i, j);
				if (isCV(Long.parseLong(s1))==true && isvisited(visited, i, j) == true) {
					c++;
					for (int k = i;  k< j; k++) {
						visited[k] = true;
					}
				}
				
			}
		}
		
		System.out.println(c);
	}
	
	public static boolean isvisited(boolean[] visited, int i , int j ) {
		for (int k = i;  k< j; k++) {
			if(visited[k]  == true) {
				return false;
			}
		}
		return true;
	}
	
	public static boolean isCV(long n) {
		if(n == 0 || n ==1) {
			return false;
		}
		int[] arr= {2, 3, 5, 7, 11, 13, 17, 19, 23, 29};
		for (int i = 0; i < arr.length; i++) {
			if(n == arr[i]) {
				return true;
			}
		}
		for (int i = 0; i < arr.length; i++) {
			if(n%arr[i]==0) {
				return false;
			}
		}
		return true;
	}

}

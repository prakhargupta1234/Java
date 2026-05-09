package Solve;

import java.util.Scanner;
import java.util.*;

public class Spy_Detected {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int t= sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			int [] arr= new int[n];
			
			Map<Integer, Integer> map= new HashMap<>();
			for (int j = 0; j < arr.length; j++) {
				arr[j]= sc.nextInt();
				map.put(arr[j], map.getOrDefault(arr[j], 0)+1);
			}
			int val=-1;
			for(int key: map.keySet()) {
				if(map.get(key)==1) {
					val= key;
					break;
				}
			}
			int idx=-1;
			for(int j=0;j<n;j++) {
				if(arr[j]== val) {
					idx= j;
				}
			}
			System.out.println(idx+1);
		}

	}

}

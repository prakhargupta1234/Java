package Lec7;

import java.util.Scanner;

public class max2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
				Scanner sc = new Scanner(System.in);
				int n = sc.nextInt();
				int[] arr= new int[n];
				for (int i = 0; i < arr.length; i++) {
					arr[i]= sc.nextInt();
				}
				System.out.println(Maximun(arr));


			}
			public static int Maximun(int[] arr) {
				int max = Integer.MIN_VALUE;   //arr[0];
				for(int i =0; i<arr.length; i++) {
					
				max= Math.max(arr[i],max);
					
					
				}
				return max;
			}


			

		}

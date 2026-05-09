package StringAssignment;

import java.util.Scanner;

public class Form_Biggest_Number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int t= sc.nextInt();
		for (int i = 0; i <t; i++) {
			int n = sc.nextInt();
			int[] arr= new int[n];
			for (int j = 0; j < arr.length; j++) {
				arr[j]= sc.nextInt();
			}
			System.out.println(Biggest_Number(arr));
			
		}
	}

	public static String Biggest_Number(int[] arr) {
		
		for (int turn = 1; turn < arr.length; turn++) {
			for (int i = 0; i < arr.length-turn; i++) {
				String s1= String.valueOf(arr[i]);
				String s2= String.valueOf(arr[i+1]);
				if (s1.compareTo(s2)>0) {
					int temp = arr[i];
					arr[i]= arr[i+1];
					arr[i+1]= temp;
				}
			}
		}
		
		String ans="";
		for (int i = arr.length-1; i >=0; i--) {
			ans= ans+arr[i];
		}
		
		return ans;
	}

}

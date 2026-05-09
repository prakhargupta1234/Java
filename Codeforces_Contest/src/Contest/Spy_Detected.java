package Contest;

import java.util.Scanner;

public class Spy_Detected {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int t= sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			int[] arr= new int[n];
			for (int j = 0; j < arr.length; j++) {
				arr[j]= sc.nextInt();
			}
			
			System.out.println(Spy_Detected(arr));
		}
	}

	public static int Spy_Detected(int[] arr) {
		
		int vote=1;
		int element=arr[0];
		for (int i =1; i < arr.length; i++) {
			if (arr[i]==element) {
				vote++;
			}else {
				vote--;
				if (vote==0) {
					element= arr[i];
					vote=1;
				}
			}
		}
		
		for (int i = 0; i < arr.length; i++) {
			if (arr[i]!= element) {
				return i+1;
			}
			
		}
		
		return -1;
	}

}

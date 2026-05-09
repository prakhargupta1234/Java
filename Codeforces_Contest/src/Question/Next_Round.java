package Question;

import java.util.Scanner;

public class Next_Round {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int n = sc.nextInt();
		int k= sc.nextInt();
		
		int[] arr= new int[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i]= sc.nextInt();
		}
		
		int c=0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i]>=arr[k-1]&& arr[i]!=0) {
				c++;
			}
			
		}
		
		System.out.println(c);
	}

}

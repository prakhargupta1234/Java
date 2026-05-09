package Array_Assignment1;

import java.util.Scanner;

public class AlexGoesShopping {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr= new int[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i]=sc.nextInt();
		}
		int t = sc.nextInt();
		for (int i = 0; i <t; i++) {
			int val = sc.nextInt();
			int quant= sc.nextInt();
			if (Shopping(arr, val, quant)) {
				System.out.println("YES");
			}else {
				System.out.println("NO");
			}
			
		}
		

	}
	public static boolean Shopping(int[] arr,int val, int quant) {
		int count=0;
		for (int i = 0; i < arr.length; i++) {
			if (val%arr[i]==0) {
				count++;
			}
		}
		if (count>=quant) {
			return true;
		}else {
			return false;
		}
		
	}

}

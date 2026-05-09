package Contest;

import java.util.Scanner;

public class Product_Equal_Sum {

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
			
			System.out.println(Product_Equal_Sum(n,arr));
		}
	}

	private static int  Product_Equal_Sum(int n, int[] arr) {
		int c=0;
		//c= c+n;
		for (int i = 0; i < arr.length; i++) {
			long prod=1;
			long s=0;
			
			for (int j = i; j < n; j++) {
				prod= prod*arr[j];
				s= s+arr[j];
				if (prod==s) {
					c++;
				}
				
				if (prod>1000000) {
					break;
				}
			}
		}
		
		return c;
	}

}

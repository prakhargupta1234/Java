package Lec25;

import java.util.Scanner;
import java.util.Stack;

public class StockSpan {

	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr= new int[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i]=sc.nextInt();
		}
		CalculateStockSpan(arr);
	}
	
	public static void CalculateStockSpan(int[] arr) {
		Stack<Integer > st = new Stack<Integer>();
		int[] ans = new int[arr.length];
		for (int i = 0; i < ans.length; i++) {
			while (!st.isEmpty()&& arr[i]>arr[st.peek()]) {
				st.pop();
			}
			//span calculation
			if (st.isEmpty()) {
				ans[i]=i+1;
			}else {
				ans[i]=i-st.peek();
			}
			st.push(i);
			
		}
		
		for (int i = 0; i < ans.length; i++) {
			System.out.print(ans[i]+" ");
		}
	}

}

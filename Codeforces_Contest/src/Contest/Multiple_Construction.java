package Contest;

import java.util.Scanner;

public class Multiple_Construction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n= sc.nextInt();
			
			int [] result= Multiple_Construction(n);
			for (int j = 1; j < result.length; j++) {
				System.out.print(result[j]+" ");
			}
			
			System.out.println();
		}
	}

	private static int[] Multiple_Construction(int n) {
		
		int size= 2*n;
		int[] ans= new int[size+1];
		boolean [] track = new boolean[size+1];
		int idx=1;
		
		for (int i = n; i>=1; i--) {
			
			
			while (track[idx]) {
				idx++;
			}
			
			int j=idx;
			int k= j+i;
			
			while (k<=size&&track[k]) {
				k=k+i;
			}
			
			ans[j]=i;
			ans[k]=i;
			track[k]=true;
			track[j]= true;
		
			
		}
		
		return ans;
	}

}

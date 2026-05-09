package Contest;

import java.util.Scanner;

public class No_4_Please {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int  t= sc.nextInt();
		for(int i=0;i<t;i++){
		    int n = sc.nextInt();
		    int [] arr= new int[n];
		    for (int j = 0; j < arr.length; j++) {
				arr[j]= sc.nextInt();
			}
		    System.out.println(No_4_Please(arr, n));
		    
	}

}

	private static int No_4_Please(int[] arr, int n) {
		int c1=0;
		int c2=0;
		int c3=0;
		for (int i = 0; i < arr.length; i++) {
			if(arr[i]==1) {
				c1++;
			}else if (arr[i]==2) {
				c2++;
			}else if (arr[i]==3) {
				c3++;
			}
		}
		
		int ans=0;
		ans = Math.min(c1, c3)+Math.max(0, c2-1);
		return ans;
	}
}
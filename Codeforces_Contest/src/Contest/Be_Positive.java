package Contest;

import java.util.Scanner;

public class Be_Positive {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int t= sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			int[]arr= new int[n];
			for (int j = 0; j < arr.length; j++) {
				arr[j]=sc.nextInt();
			}
			
			System.out.println(Be_Positive(arr));
		}

	}

	private static int Be_Positive(int[] arr) {
		int z=0;
		int neg=0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i]==0) {
				z++;
			}else if (arr[i]==-1) {
				neg++;
			}
		}
		
		int res= z+(neg%2)*2;
		return res;
	}

}

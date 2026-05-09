package Lec4;

import java.util.Scanner;

public class PatternHourGlass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		5 4 3 2 1 0 1 2 3 4 5
//        4 3 2 1 0 1 2 3 4 
//          3 2 1 0 1 2 3 
//            2 1 0 1 2 
//              1 0 1 
//                0 
//              1 0 1 
//            2 1 0 1 2 
//          3 2 1 0 1 2 3 
//        4 3 2 1 0 1 2 3 4 
//      5 4 3 2 1 0 1 2 3 4 5
		
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int space = 0; 
		int star = 2*n+1;
		int i =1;
		for( i=1 ; i<=2*n+1; i++) {
			
			//space
			for(int l = 1; l<=space; l++) {
				System.out.print("  ");
			}
							//star
			int c= n-space;

				 for (int k = c; k >= 0; k--) {
		                System.out.print(k + " ");
		            }
				for (int k = 1; k <= c; k++) {
	                System.out.print(k + " ");
	            }

			System.out.println();
			if(i <= n) {
				star-=2;
				space+=1;
			}else {
				star+=2;
				space-=1;
			}
		}

	}

}

package Lec3;

public class Pattern13{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 5;
		int star = 1;
		int row = 1;
		int space = n-1;
		while(row<=2*n-1) {
			
			int j=1;
			while(j<= star) {
				System.out.print(" * ");
				j++;
			}
			// mirror
			if(row<n) {
				
				star++;
			}else {
				
				star--;
			}
			
			
			System.out.println();
			
			row++;
		}

	}

}

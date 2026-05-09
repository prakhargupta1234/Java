package Lec3;

public class Pattern14{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 5;
		int star = 1;
		int row = 1;
		int space = n-1;
		while(row<=2*n-1) {
			int i =1;
			//space
			while(i<=space) {
				System.out.print("   ");
				i++;
			}
			int j=1;
			while(j<= star) {
				System.out.print(" * ");
				j++;
			}
			// mirror
			if(row<n) {
				space--;
				star++;
			}else {
				space++;
				star--;
			}
			
			
			System.out.println();
			
			row++;
		}

	}

}

package Lec2;

public class Pattern10 {

	public static void main(String[] args) {

				int n = 5;
				int star = 2*n-1;
				int row = 1;
				int space =0;
				while(row<=n) {
					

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
					
					
					
					System.out.println();
					space++;
					star-=2;
					row++;
				}

	}

}

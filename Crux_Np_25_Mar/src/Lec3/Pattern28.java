package Lec3;

public class Pattern28 {

	public static void main(String[] args) {

		int n = 5;
		int star = 1;
		int row = 1;
		int space = n - 1;
		while (row <= n) {

			int i = 1;
			// space
			while (i <= space) {
				System.out.print("   ");
				i++;
			}

			int j = 1;
			int val = row;
			
			while (j <= star) {
				
				System.out.print(" "+val+" ");
				if(j < star/2+1) {
				val++;}
				else {
					val--;
				}
				j++;
			}

			System.out.println();
			space--;
			star += 2;
			row++;
		}
	}

}

package Lec3;

public class Pattern266{

	public static void main(String[] args) {

		int n = 5;
		int star = 1;
		int row = 1;
		int c=1;
		int space = n-1;
		while(row<=n) {
			
			int i =1;
			//space
			while(i<=space) {
				System.out.print("\t");
				i++;
			}
			
			
			int j=1;
			while(j<= star) {
				
				System.out.print( c+"\t" );
				c++;
			
				j++;
			}
			
			System.out.println();
			space--;
			star+= 2;
			row++;
		}
	}

}

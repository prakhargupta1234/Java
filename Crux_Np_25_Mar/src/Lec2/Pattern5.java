package Lec2;

public class Pattern5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n =5; 
		int row = n;
		int i =1;
		while(i<= row) {
			int j = 1;
			while(j<=i -1) {
				System.out.print("   ");
				j++;
			}
			int k = 1;
			while(k<=n-i+1) {
				System.out.print(" * ");
				k++;
			}
			System.out.println();
			i++;
		}

	}

}

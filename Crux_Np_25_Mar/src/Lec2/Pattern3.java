package Lec2;

public class Pattern3{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 5;
		int row = n;
		int i=1;
		while(i<=row){
			int j=1;
			while(j<=n-i+1) {
				System.out.print(" * ");
				j++;
			}
			System.out.println();
			i++;
		}

	}

}

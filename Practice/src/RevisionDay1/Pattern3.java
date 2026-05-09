package RevisionDay1;

public class Pattern3{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 5;
		int i =5;
		while(i>=1) {
			int j=1;
			while(j<=i-1) {
				System.out.print("   ");
				j++;
			}
			int k=1;
			while(k<=(n-i)+1) {
				System.out.print(" * ");
				k++;
			}
			
			
			System.out.println();
			i--;
		}

	}

}

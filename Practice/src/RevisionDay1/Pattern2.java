package RevisionDay1;

public class Pattern2{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 5;
		int i =1;
		while(i<=n) {
			int j = 5;
			while(j>=i) {
				System.out.print(" * ");
				j--;
			}
			System.out.println();
			i++;
		}

	}

}

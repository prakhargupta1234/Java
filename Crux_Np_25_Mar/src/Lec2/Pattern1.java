package Lec2;

public class Pattern1 {

	public static void main(String[] args) {
	
		int n = 5;
		int star =n;
		
		int Row = 1;
		
		while(Row<=n) {
			int i =1;
			while(i<=star) {
				System.out.print(" * ");
				i++;
			}
			System.out.println();
			Row++;
		}
	}

}

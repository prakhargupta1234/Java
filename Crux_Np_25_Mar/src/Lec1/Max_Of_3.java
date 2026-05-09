package Lec1;

public class Max_Of_3 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = 8;
		int b = 15;
		int c = 7;

		if (a < b || a < c) {
			if (b < c) {
				System.out.println("C is Greater  ");
			} else {
				System.out.println("B is Greater ");
			}
		} 
		else {
			System.out.println("A is Greater");

		}

	}

}



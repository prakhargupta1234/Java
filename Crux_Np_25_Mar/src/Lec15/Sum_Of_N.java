package Lec15;

public class Sum_Of_N {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 5;
		System.out.println(sum(n));
	}

	public static int sum(int n) {
		if (n <= 1) {
			return 1;
		}
		int p = sum(n - 1);
		return p + n;
	}

}

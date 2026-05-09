package Lec15;

public class Print_decreasing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n =5;
		PD(n);
	}
	public static void PD(int n) {
		if(n == 1) {
			System.out.println(1);
			return;
		}
		System.out.println(n);
		PD(n-1);
	}
}

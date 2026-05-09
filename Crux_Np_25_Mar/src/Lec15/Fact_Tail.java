package Lec15;

public class Fact_Tail {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n =5;
		System.out.println(fac(n,1));
	}
	public static int fac(int n ,int i ) {
		if(n == 0) {
			return i;
		}
		return fac(n-1, i*n);
	}
}

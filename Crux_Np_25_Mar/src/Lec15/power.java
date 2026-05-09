package Lec15;

public class power {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a =3;
		int n =4;
		System.out.println(pow(a,n));
	}
	public static int pow(int a, int n) {
		int c =0;
		
		if(n==0) {
			return 1;
		}
		int p = pow(a,n-1);
		return p*a;
	}

}

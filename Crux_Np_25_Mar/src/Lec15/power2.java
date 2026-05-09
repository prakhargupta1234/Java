package Lec15;

public class power2{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a =3;
		int n =4;
		System.out.println(pow(a,n));
	}
	public static int pow(int a, int n) {
		int c =0;
		int p =1;
		if(c<n) {
			p = pow(a,n);
			return p*a;	
			c++;
		}
	
		
	}

}

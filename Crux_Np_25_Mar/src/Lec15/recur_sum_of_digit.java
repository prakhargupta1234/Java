package Lec15;

public class recur_sum_of_digit {

	public static void main(String[] args) {
		System.out.println(reverse(123,0));
	}
	public static int reverse(int n, int n2) {
		if(n<0) {
			return 0;
		}
		int i =0;
		int rem= n%10;
		int rev= rem+10^i;
		i++;
		return reverse(n/10,0);
		
	}

}

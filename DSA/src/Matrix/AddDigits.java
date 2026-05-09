package Matrix;

public class AddDigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 38;
		System.out.println(AddDigit(n));
	}

	static int sum = 0;

	public static int AddDigit(int n) {
//		while (CountDigit(n) > 1) {
//			n = sum;
//		}
//
//		return sum;
		
		//optimapl
		
		if (n==0) {
			return 0;
		}
		
		if (n%9==0) {
			return 9;
		}
		
		return n%9;
	}

	public static int CountDigit(int n) {
		sum = 0;
		int count = 0;
		while (n > 0) {
			sum = sum + n % 10;
			n = n / 10;
			count++;
		}

		return count;
	}

}

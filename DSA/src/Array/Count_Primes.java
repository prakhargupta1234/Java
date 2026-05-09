package Array;

public class Count_Primes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 0;
		System.out.println(Count_Primes(n));
	}

	public static int Count_Primes(int n) {
		if (n == 0 || n == 1) {
			return 0;
		}
		int[] arr = new int[n];
		arr[0] =  1;
		arr[1] =1;
		int c = 0;
		for (int i = 2; i < arr.length; i++) {
			if (arr[i] == 0) {
				for (int j = 2; i * j < arr.length; j++) {
					arr[i * j] = 1;
				}
			}
		}

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == 0) {
				c++;
			}
		}

		return c;
	}
}

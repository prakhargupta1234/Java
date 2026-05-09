package Lec6;
import java.util.Scanner;

public class armstrongnum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n1= sc.nextInt();
		int n2= sc.nextInt();
		int rem;
		for (int i = n1; i <= n2; i++) {
			int newnum = i;
			int sum = 0;
			for (int j = i; j > 0; j = j / 10) {
				rem = j % 10;
				sum = sum + (rem * rem * rem);

			}
			if (sum == newnum) {
				System.out.println(sum);
			}
		}

	}

}

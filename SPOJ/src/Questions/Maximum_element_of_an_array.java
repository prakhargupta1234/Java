package Questions;

import java.util.Scanner;

public class Maximum_element_of_an_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

		while (true) {
			int n = sc.nextInt();
			if (n==0) {
				break;
			}
				int[] arr = new int[n];
				for (int j = 0; j < arr.length; j++) {
					arr[j] = sc.nextInt();
				}

				System.out.println(Maximum_element_of_an_array(arr));
			
			
		}

	}

	private static int Maximum_element_of_an_array(int[] arr) {

		int max = Integer.MIN_VALUE;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > max) {
				max = arr[i];
			}

		}
		return max;
	}

}

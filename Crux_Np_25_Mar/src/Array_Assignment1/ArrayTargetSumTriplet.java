package Array_Assignment1;
import java.util.Arrays;
import java.util.Scanner;

public class ArrayTargetSumTriplet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		int target = sc.nextInt();
		Triplet(arr, target);

	}

	public static void Triplet(int[] arr, int target) {
		Arrays.sort(arr);
		for (int i = 0; i < arr.length; i++) {
			int j = i + 1;
			int k = arr.length - 1;

			while (j < k) {
				int sum = arr[i] + arr[j] + arr[k]  ;
				if (sum == target) {
					System.out.println(arr[i] + ", " + arr[j] + " and " + arr[k]);
					j++;
					k--;
				} else if (sum < target) {
					j++;
				} else {
					k--;
				}
			}
		}

	}

}

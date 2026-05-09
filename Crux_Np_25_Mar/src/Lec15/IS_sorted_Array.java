package Lec15;

public class IS_sorted_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = { 1,3,3,5,67};
		System.out.println(sorted(arr, 0));

	}

	public static boolean sorted(int[] arr, int i) {
		if (arr.length - 1 == i) {
			return true;
		}
		if (arr[i] > arr[i + 1]) {
			return false;
		}

		return sorted(arr, ++i);  // i+1
	}
}

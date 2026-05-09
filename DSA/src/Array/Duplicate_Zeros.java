package Array;

public class Duplicate_Zeros {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr = { 1, 0, 2, 3, 0, 4, 5, 0 };
		Duplicate_Zero(arr);
	}

	public static void Duplicate_Zero(int[] arr) {

		int i = 0;
		int j = 0;
		int[] ans = new int[arr.length];
		while (j < arr.length) {
			if (arr[i] == 0 && j < arr.length - 1) {
				ans[j++] = arr[i];
				ans[j] = arr[i];
				i++;
				j++;
			} else {
				ans[j] = arr[i];
				i++;
				j++;

			}
		}
		
		for (int k = 0; k < ans.length; k++) {
			arr[k]= ans[k];
		}
		for (int k = 0; k < ans.length; k++) {
			System.out.print(ans[k] + " ");
		}
	}

}

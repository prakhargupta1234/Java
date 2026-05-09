package Sorting;

public class SortanArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = { 5, 2, 3, 1 };
		int[] r = SortArray(arr, 0, arr.length - 1);
		for (int i = 0; i < r.length; i++) {
			System.out.print(r[i]+ " ");
		}
	}

	public static int[] SortArray(int[] arr, int si, int ei) {
		if (si == ei) {
			int[] bs = new int[1];

			bs[0] = arr[si];
			return bs;
		}
		int mid = (si + ei) / 2;
		int[] f = SortArray(arr, si, mid);
		int[] s = SortArray(arr, mid + 1, ei);
		return Merge(f, s);
	}

	public static int[] Merge(int[] arr1, int[] arr2) {
		int n = arr1.length;
		int m = arr2.length;
		int[] arr = new int[n + m];

		int i = 0;
		int k = 0;
		int j = 0;

		while (i < n && j < m) {
			if (arr1[i] < arr2[j]) {
				arr[k] = arr1[i];
				i++;
				k++;
			} else {
				arr[k] = arr2[j];
				k++;
				j++;
			}
		}

		while (i < n) {
			arr[k] = arr1[i];
			k++;
			i++;
		}

		while (j < m) {
			arr[k] = arr2[j];
			k++;
			j++;
		}

		return arr;
	}
}

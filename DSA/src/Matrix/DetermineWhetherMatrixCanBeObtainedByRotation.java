package Matrix;

public class DetermineWhetherMatrixCanBeObtainedByRotation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] arr = { { 0, 0, 0 }, { 0, 1, 0 }, { 1, 1, 1 } };
		int[][] arr1 = { { 1, 1, 1 }, { 0, 1, 0 }, { 0, 0, 0 } };
		System.out.println(ObtainedByRotation(arr, arr1));
	}

	public static boolean ObtainedByRotation(int[][] arr1, int[][] arr2) {
		for (int i = 0; i < 4; i++) {
			if (DetermineWhetherMatrix(arr1, arr2)) {
				return true;
			}
			Rotate(arr1);
			
		}
		return false;
	}

	public static boolean DetermineWhetherMatrix(int[][] arr1, int[][] arr2) {

		for (int i = 0; i < arr2.length; i++) {

			for (int j = 0; j < arr2[0].length; j++) {
				if (arr1[i][j] != arr2[i][j]) {
					return false;
				}
				

			}
		}
		return true;
	}

	public static void Rotate(int[][] arr1) {

		// transpose
		for (int i = 0; i < arr1.length; i++) {
			for (int j = i + 1; j < arr1.length; j++) {
				int temp = arr1[i][j];
				arr1[i][j] = arr1[j][i];
				arr1[j][i] = temp;
			}
		}

		// reverse
		for (int i = 0; i < arr1.length; i++) {
			int j = 0;
			int k = arr1.length - 1;
			while (j < k) {
				int temp = arr1[i][j];
				arr1[i][j] = arr1[i][k];
				arr1[i][k] = temp;
				j++;
				k--;
			}
		}

	}
}

package Matrix;

public class SetMatrixZeroes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] arr = { { 1, 1, 1 }, { 1, 0, 1 }, { 1, 1, 1 } };
		CetZeroes(arr);
	}

	public static void CetZeroes(int[][] arr) {
		int[][] ans = new int[arr.length][arr[0].length];
        for (int i = 0; i < arr.length; i++) {
            ans[i] = arr[i].clone();
        }
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[0].length; j++) {
				if (arr[i][j] == 0) {
					Zeros(ans, i, j);
				}
			}
		}

		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[0].length; j++) {
				System.out.print(ans[i][j] + " ");
			}
			System.out.println();
		}
	}

	public static void Zeros(int[][] arr, int i, int j) {
		for (int k = 0; k < arr[0].length; k++) {
			arr[i][k]=0;
		}
		
		for (int k = 0; k < arr.length; k++) {
			arr[k][j]=0;
		}
	}

}

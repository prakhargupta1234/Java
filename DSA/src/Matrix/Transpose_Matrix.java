package Matrix;

public class Transpose_Matrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] arr = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
	}

	public static int[][] Transpose_Matrix(int[][] arr) {
		int[][] ans= new int[arr[0].length][arr.length];
		for (int i = 0; i < arr[0].length; i++) {
			for (int j = 0; j < arr.length; j++) {
				ans[i][j]= arr[j][i];
			}
		}
		return ans;
	}
}

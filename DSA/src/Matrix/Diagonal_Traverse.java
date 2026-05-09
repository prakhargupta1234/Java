package Matrix;

public class Diagonal_Traverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] arr = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };

	}

	public int[] Diagonal_Traverse(int[][] arr) {
		int m = arr.length;// row
		int n = arr[0].length;// col

		int[] ans = new int[n * m];
		int idx = 0;
		int row = 0;
		int col = 0;
		boolean up = true;
		while (row < m && col < n) {

			if (up) {

				while (row > 0 && col < n - 1) {

					ans[idx++] = arr[row][col];
					row--;
					col++;

				}
				ans[idx++] = arr[row][col];
				if (col == n - 1) {
					row++;
				} else {
					col++;
				}
				up = false;
			} 
			
			else {
				while (row<m-1 && col >0) {

					ans[idx++] = arr[row][col];
					row++;
					col--;

				}
				ans[idx++] = arr[row][col];
				if (row == m - 1) {
					col++;
				} else {
					row++;
				}
				up = true;
			}

		}

		return ans;

	}

}

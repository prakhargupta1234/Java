package Lec12;

public class two_D_matrix_leetcode {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] matrix = { { 1, 4, 7, 11, 15 }, { 2, 5, 8, 12, 19 }, { 3, 6, 9, 16, 22 }, { 10, 13, 14, 17, 24 },
				{ 18, 21, 23, 26, 30 } };
		System.out.println(matrix_search(matrix,13));
	}

	public static boolean matrix_search(int matrix[][], int target) {
		// TODO Auto-generated method stub]
		int row =0;
		int col= matrix[0].length-1;
		while(row<matrix.length && col>=0) {
			if (matrix[row][col] == target) {
				return true;
				
			} 
			else if(matrix[row][col] > target) {
				col--;
			}
			
			else {
				row++;
			}
		}
		return false;
	}

}

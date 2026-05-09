package Matrix;

public class CheckifMatrix_X_Matrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] arr = { { 2, 0, 0, 1 }, { 0, 3, 1, 0 }, { 0, 5, 2, 0 }, { 4, 0, 0, 2 } };
		System.out.println(CheckXMatrix(arr));
	}

	public static boolean CheckXMatrix(int[][] arr) {
		int n = arr.length-1;
		for (int i = 0; i < arr.length; i++) {
				for (int j = 0; j < arr.length; j++) {
					if (i==j||i+j==n) {
						if (arr[i][j]==0) {
							return false;
						}
					}
					else if (arr[i][j]!= 0) {
						return false;
					} 
					
				}	
		}
		return true;
	}
}

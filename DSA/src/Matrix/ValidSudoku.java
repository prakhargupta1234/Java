package Matrix;

public class ValidSudoku {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		char[][] arr = { 
			    { '5', '3', '.', '.', '7', '.', '.', '.', '.' },
			    { '6', '.', '.', '1', '9', '5', '.', '.', '.' },
			    { '.', '9', '8', '.', '.', '.', '.', '6', '.' },
			    { '8', '.', '.', '.', '6', '.', '.', '.', '3' },
			    { '4', '.', '.', '8', '.', '3', '.', '.', '1' },
			    { '7', '.', '.', '.', '2', '.', '.', '.', '6' },
			    { '.', '6', '.', '.', '.', '.', '2', '8', '.' },
			    { '.', '.', '.', '4', '1', '9', '.', '.', '5' },
			    { '.', '.', '.', '.', '8', '.', '.', '7', '9' }
			};

		System.out.println(Sudoku(arr));
	}

	public static boolean Sudoku(char[][] arr) {
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[0].length; j++) {
				char val = arr[i][j];
				if (val!= '.') {
					if (issafe(arr,i, j,val)== false) {
						return false;
					}
				}
			}
		}
		
		return true;
	}

	public static boolean issafe(char[][] grid, int row, int col, char val) {
		// row
		for (int i = 0; i < grid.length; i++) {
			if (i!=col&&grid[row][i] == val) {
				return false;
			}
		}

		// col
		for (int i = 0; i < grid.length; i++) {
			if (i!= row&&grid[i][col] == val) {
				return false;
			}
		}

		// #x# matrix
		int r = row - row % 3;
		int c = col - col % 3;
		for (int i = r; i < r + 3; i++) {
			for (int j = c; j < c + 3; j++) {
				if ((i!=row|| j!=col)&&grid[i][j] == val) {
					return false;
				}
			}

		}
		return true;
	}
}

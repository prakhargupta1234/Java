package Matrix;

import java.security.Identity;


public class Sudoku_Solver {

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

		Sudoku(arr,0,0);
		
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[0].length; j++) {
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}
	}

	public  static boolean Sudoku(char[][] arr, int row, int col) {
		
		if (col==9) {
			row++;
			col=0;
		}
		if (row==9) {
			return true;
		}
		if (arr[row][col]!='.') {
			return Sudoku(arr, row, col+1);
		}else {
			for (int val = 1; val<=9; val++) {
				if (isitsafe(arr, row,col,val)) {
					
					arr[row][col]=(char)(val+'0');
					boolean ans= Sudoku(arr, row, col+1);
					if (ans) {
						return true;
					}
					arr[row][col]='.';
				}
			}
		}
		return false;
	}

	public static boolean isitsafe(char[][] arr, int row, int col, int val) {
		
		 char ch = (char)(val + '0');
		for (int j = 0; j < arr.length; j++) {
			if (arr[row][j]==ch) {
				return false;
			}
		}
		
		for (int j = 0; j < arr.length; j++) {
			if (arr[j][col]==ch) {
				return false;
			}
		}
		
		int r= row-row%3;
		int c= col-col%3;
		
		for (int j = r; j < r+3; j++) {
			for (int k = c; k < c+3; k++) {
				if (arr[j][k]==ch) {
					return false;
				}
			}
		}
		
		return true;
	}

}

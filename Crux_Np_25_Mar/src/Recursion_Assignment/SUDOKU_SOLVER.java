package Recursion_Assignment;

import java.awt.Taskbar.State;
import java.util.Scanner;

public class SUDOKU_SOLVER {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int[][] arr= new int[9][9];
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length; j++) {
				arr[i][j]= sc.nextInt();
			}
		}
		SUDOKU_SOLVER(arr, 0, 0);
		Display(arr);
	}
	public static boolean  SUDOKU_SOLVER(int[][] arr, int row, int col) {
		
		if (col ==9) {
			col=0;
			row++;
		}
		
		if (row==9) {
			return  true;
		}
		
		if (arr[row][col]!=0) {
			return SUDOKU_SOLVER(arr, row, col+1);
		}else {
			for (int i = 1; i <= 9; i++) {
				if (isitsafe(arr, row, col,i)) {
					arr[row][col]=i;
					boolean ans= SUDOKU_SOLVER(arr, row, col+1);
					if (ans) {
						return true;
					}
					
					arr[row][col]=0;
				}
			}
		}
		return false;
		
	}
	private static boolean isitsafe(int[][] arr, int row, int col, int i) {
		// TODO Auto-generated method stub
		for (int j = 0; j < 9; j++) {
			if (arr[row][j]==i) {
				return false;
			}
		}
		
		for (int j = 0; j < 9; j++) {
			if (arr[j][col]==i) {
				return false;
			}
		}
		row = row- row%3;
		col= col- col%3;
		
		for (int j = row; j < row+3; j++) {
			for (int k = col; k < col+3; k++) {
				if (arr[j][k]==i) {
					return false;
				}
			}
		}
		
		return true;
	}
	private static void Display(int[][] arr) {
		// TODO Auto-generated method stub
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[0].length; j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		
	}

}

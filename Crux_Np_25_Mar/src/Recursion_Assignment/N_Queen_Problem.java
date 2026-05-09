package Recursion_Assignment;

import java.util.Scanner;

public class N_Queen_Problem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int n = sc.nextInt();
		boolean[][] board=new boolean[n][n];
		
		Print(board, n, 0);
		System.out.println(c);
	}
	static int c=0;
	public static void Print(boolean[][] board, int tq, int row) {
		if (tq==0) {
			Display(board);
			c++;
			return;
		}
		
		for (int col = 0; col < board.length; col++) {
			if (isitsafe(board, row, col)) {
				board[row][col]= true;
				Print(board, tq-1, row+1);
				board[row][col]= false;
			}
		}
		
	}
	private static void Display(boolean[][] board) {
		// TODO Auto-generated method stub
		int n = board.length;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j]) {
                    sb.append("{").append(i + 1).append("-").append(j + 1).append("} ");
                }
            }
        }
        System.out.print(sb.toString().trim() + "   ");

		
	}
	private static boolean isitsafe(boolean[][] board, int row, int col) {
		
		int r= row;
		while (r>=0) {
			if (board[r][col]==true) {
				return false;
			}
			r--;
		}
		r= row;
		int c= col;
		while (r>=0&&c>=0) {
			if (board[r][c]==true) {
				return false;
			}
			r--;
			c--;
		}
		
		r= row;
		c= col;
		while (r>=0&&c<board[0].length) {
			if (board[r][c]==true) {
				return false;
			}
			r--;
			c++;
		}
		
		return true;
	}

}

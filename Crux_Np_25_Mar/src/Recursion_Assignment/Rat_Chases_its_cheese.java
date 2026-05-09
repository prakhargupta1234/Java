package Recursion_Assignment;

import java.awt.DisplayMode;
import java.util.Scanner;

public class Rat_Chases_its_cheese {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int n = sc.nextInt();
		int m = sc.nextInt();
		char [][] maze= new char[n][m];
		for (int i = 0; i < maze.length; i++) {
			String s= sc.next();
			for (int j = 0; j < maze[0].length; j++) {
				maze[i][j]= s.charAt(j);
			}
		}
		int[][] ans= new int[n][m];
		if (!PrintPath(maze, 0, 0, ans)) {
			System.out.println("NO PATH FOUND");
		}
	}
	
	public static boolean PrintPath(char[][] maze, int row, int col, int[][] ans) {
		if (row<0||col<0||row>=maze.length  || col>=maze[0].length||maze[row][col]=='X') {
			return false; 
		}
		
		maze[row][col]='X';
		ans[row][col]=1;
		if (row==maze.length-1&&col==maze[0].length-1) {
			Display(ans);
			return true;
		}
		
		if (PrintPath(maze, row-1, col, ans)) {
			return true;
		}
		if(PrintPath(maze, row, col-1, ans)) {
			return true;
		}
		if(PrintPath(maze, row+1, col, ans)) {
			return true;
		}
		if(PrintPath(maze, row, col+1, ans)) {
			return true;
		}
		maze[row][col]='O';
		ans[row][col]=0;
		
		return false;
	}

	private static void Display(int[][] ans) {
		// TODO Auto-generated method stub
		for (int i = 0; i < ans.length; i++) {
			for (int j = 0; j < ans[0].length; j++) {
				System.out.print(ans[i][j]+" ");
			}
			System.out.println();
		}
		
	}

}

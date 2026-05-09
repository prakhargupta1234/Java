package TwoDArrayAssignment;

import java.util.Scanner;

public class ArraySpiralPrintClockwise {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int row= sc.nextInt();
		int col = sc.nextInt();
		int[][] arr= new int [row][col];
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[0].length; j++) {
				arr[i][j]= sc.nextInt();
			}
		}
		
		PrintClockwise(arr);
		System.out.println("END");
		

	}
	public static void PrintClockwise(int[][] arr) {
		int minc=0;
		int minr=0;
		int maxr=arr.length-1;
		int maxc= arr[0].length-1;
		int tc= arr.length * arr[0].length;
		int c=0;
		while (c<tc) {
			
			for (int i = minc; i <= maxc&&c<tc; i++) {
				System.out.print(arr[minr][i]+", ");
				c++;
			}
			minr++;
			
			for (int i = minr; i <= maxr&&c<tc; i++) {
				System.out.print(arr[i][maxc]+", ");
				c++;
			}
			maxc--;
			
			for (int i = maxc; i>=minc&&c<tc; i--) {
				System.out.print(arr[maxr][i]+ ", ");
				c++;
			}
			maxr--;
			
			for (int i = maxr; i >=minr&&c<tc; i--) {
				System.out.print(arr[i][minc]+", ");
				c++;
			}
			minc++;
		}
		
	}

}

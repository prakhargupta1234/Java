package Array;

import java.nio.file.attribute.FileStoreAttributeView;

public class Maximum_Area_of_Longest_Diagonal_Rectangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] arr = { { 4, 7 }, { 8, 9 }, { 5, 3 }, { 6, 10 }, { 2, 9 }, { 3, 10 }, { 2, 2 }, { 5, 8 }, { 5, 10 },
				{ 5, 6 }, { 8, 9 }, { 10, 7 }, { 8, 9 }, { 3, 7 }, { 2, 6 }, { 5, 1 }, { 7, 4 }, { 1, 10 }, { 1, 7 },
				{ 6, 9 }, { 3, 3 }, { 4, 6 }, { 8, 2 }, { 10, 6 }, { 7, 9 }, { 9, 2 }, { 1, 2 }, { 3, 8 }, { 10, 2 },
				{ 4, 1 }, { 9, 7 }, { 10, 3 }, { 6, 9 }, { 9, 8 }, { 7, 7 }, { 5, 7 }, { 5, 4 }, { 6, 5 }, { 1, 8 },
				{ 2, 3 }, { 7, 10 }, { 3, 9 }, { 5, 7 }, { 2, 4 }, { 5, 6 }, { 9, 5 }, { 8, 8 }, { 8, 10 }, { 6, 8 },
				{ 5, 1 }, { 10, 8 }, { 7, 4 }, { 2, 1 }, { 2, 7 }, { 10, 3 }, { 2, 5 }, { 7, 6 }, { 10, 5 }, { 10, 9 },
				{ 5, 7 }, { 10, 6 }, { 4, 3 }, { 10, 4 }, { 1, 5 }, { 8, 9 }, { 3, 1 }, { 2, 5 }, { 9, 10 }, { 6, 6 },
				{ 5, 10 }, { 10, 2 }, { 6, 10 }, { 1, 1 }, { 8, 6 }, { 1, 7 }, { 6, 3 }, { 9, 3 }, { 1, 4 }, { 1, 1 },
				{ 10, 4 }, { 7, 9 }, { 4, 5 }, { 2, 8 }, { 7, 9 }, { 7, 3 }, { 4, 9 }, { 2, 8 }, { 4, 6 }, { 9, 1 },
				{ 8, 4 }, { 2, 4 }, { 7, 8 }, { 3, 5 }, { 7, 6 }, { 8, 6 }, { 4, 7 }, { 25, 60 }, { 39, 52 },
				{ 16, 63 }, { 33, 56 } };

		System.out.println(Maximum_Area_of_Longest_Diagonal_Rectangle(arr));
	}

	public static int Maximum_Area_of_Longest_Diagonal_Rectangle(int[][] arr) {
		float[] arr1= new float[10000000000.0f];
		int maxarea = 0;
		int maxdiagonal = 0;
		for (int i = 0; i < arr.length; i++) {
			int length= arr[i][0];
			int bradth= arr[i][1];
		
			int diagonal=length*length+bradth*bradth;
			int area= length*bradth;
			
			if (diagonal>maxdiagonal) {
				maxarea= area;
				maxdiagonal= diagonal;
			}else if (diagonal==maxdiagonal) {
				maxarea= Math.max(area, maxarea);
			}
		}
		
		return maxarea;
	}
}

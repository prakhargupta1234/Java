package Matrix;

import java.util.ArrayList;
import java.util.List;

public class Sprial_Matrix_II {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 3;
		List<Integer> ll = new ArrayList<Integer>();
		SpiralMatrix(n, ll);
		int idx=0;
		int[][] arr= new int[n][n];
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length; j++) {
				arr[i][j]= ll.get(idx);
				idx++;
			}
		}
		
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length; j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		System.out.println(ll);
	}

	public static void SpiralMatrix(int n, List<Integer> ll) {
		int minr = 0;
		int minc = 0;
		int maxr = n;
		int maxc = n;
		int var = 1;
		int c = 0;
		int total = n * n;
		while (c < total) {
			for (int i = minc; i <= maxc && c < total; i++) {
				ll.add(var);
				var++;
				c++;
			}
			minr++;
			for (int i = minr; i <= maxr && c < total; i++) {
				ll.add(var);
				var++;
				c++;
			}
			maxc--;
			for (int i = maxc; i >= minc && c < total; i--) {
				ll.add(var);
				var++;
				c++;
			}
			maxr--;
			for (int i = maxr; i >= minr && c < total; i--) {
				ll.add(var);
				var++;
				c++;
			}
			minc++;
		}
	}

}

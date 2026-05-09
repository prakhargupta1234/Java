package Heap;

import java.util.PriorityQueue;

public class Kth_Smalles_Element_in_a_Sorted_Matrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] arr = { { 1, 5, 9 }, { 10, 11, 13 }, { 12, 13, 15 } };
		int k=8;
		System.out.println(Kth_Smalles_Element_in_a_Sorted_Matrix(arr, k));

	}

	public static int Kth_Smalles_Element_in_a_Sorted_Matrix(int[][] arr, int k) {
		PriorityQueue<Integer> heap= new PriorityQueue<Integer>();
		
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[0].length; j++) {
				
				heap.add(arr[i][j]);
			}
		}
		
		int min=0;
		for (int i = 0; i < k; i++) {
			min=heap.poll();
		}
		return min;
	}
}

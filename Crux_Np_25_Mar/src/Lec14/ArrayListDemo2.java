package Lec14;

import java.util.ArrayList;

public class ArrayListDemo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> demo = new ArrayList<>();
		demo.add(12);
		demo.add(13);// O(1)
		demo.add(12);
		demo.add(13);
		demo.add(12);
		demo.add(13);
		demo.add(12);
		demo.add(13);
		demo.add(1, 111);
		
		System.out.println(demo);
		for (int i = 0; i < demo.size(); i++) {
			System.out.print(demo.get(i)+" ");
		}
		System.out.println();
		int[] arr= new int[7];
		
		for(int a:demo) {
			System.out.print(a+ " ");
		}
		System.out.println();
		for(int a:arr) {
			System.out.print(a+ " ");
		}
	}

}

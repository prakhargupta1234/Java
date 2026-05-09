package Lec14;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class Array_List_demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> demo = new ArrayList<>();
		demo.add(12);
		demo.add(13);  // O(1)
		demo.add(1, 111);//O(n)
		System.out.println(demo);
		System.out.println(demo.get(1));
		System.out.println(demo.size());
		System.out.println(demo.remove(1));
		System.out.println(demo);
		demo.set(0, 15);
		System.out.println(demo);
		Collections.sort(demo);
		System.out.print(demo);

	}

}

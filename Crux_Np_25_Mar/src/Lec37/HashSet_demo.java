package Lec37;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class HashSet_demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashSet<Integer> set = new HashSet<Integer>();

		// add
		set.add(12);
		set.add(14123);
		set.add(423);
		set.add(1242);
		set.add(1254);
		set.add(12765);
		set.add(12765);

		System.out.println(set);

//		//get
//		
//		System.out.println(set.contains(12));
//		System.out.println(set.contains(543212));
//		
//		//remove
//		System.out.println(set.remove(12));
//		System.out.println(set.remove(4312));

		TreeSet<Integer> set1 = new TreeSet<Integer>();

		// add
		set1.add(12);
		set1.add(14123);
		set1.add(423);
		set1.add(1242);
		set1.add(1254);
		set1.add(12765);
		set1.add(12765);

		System.out.println(set1);
		
		

		LinkedHashSet<Integer> set2 = new LinkedHashSet<Integer>();

		// add
		set2.add(12);
		set2.add(14123);
		set2.add(423);
		set2.add(1242);
		set2.add(1254);
		set2.add(12765);
		set2.add(12765);

		System.out.println(set2);
		
		
		for (int v  : set) {
			System.out.print(v+" ");
		}
		System.out.println();

		

		for (int v  : set1) {
			System.out.print(v+" ");
		}
		System.out.println();

		

		for (int v  : set2) {
			System.out.print(v+" ");
		}
		System.out.println();

	}

}

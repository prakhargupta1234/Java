package Contest;

import java.util.Collections;
import java.util.Scanner;
import java.util.TreeMap;

import com.sun.tools.classfile.Annotation.element_value;

public class High_Score_Easy_Version {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		for (int i = 0; i < t; i++) {
			int n = sc.nextInt();
			int m = sc.nextInt();
			int[] arr1 = new int[n];
			int[] arr2 = new int[m];
			for (int j = 0; j < arr1.length; j++) {
				arr1[j] = sc.nextInt();
			}

			for (int j = 0; j < arr2.length; j++) {
				arr2[j] = sc.nextInt();
			}

			System.out.println(High_Score_Easy_Version(n, m, arr1, arr2));
		}
	}

	private static long High_Score_Easy_Version(int n, int m, int[] arr1, int[] arr2) {
		TreeMap<Integer, Integer> map1 = new TreeMap<Integer, Integer>( Collections.reverseOrder());
		TreeMap<Integer, Integer> map2 = new TreeMap<Integer, Integer>(Collections.reverseOrder());

		for (int i = 0; i < arr1.length; i++) {
			if (map1.containsKey(arr1[i])) {
				map1.put(arr1[i], map1.get(arr1[i]) + 1);
			} else {
				map1.put(arr1[i], 1);
			}
		}

		for (int i = 0; i < arr2.length; i++) {
			if (map2.containsKey(arr2[i])) {
				map2.put(arr2[i], map2.get(arr2[i]) + 1);
			} else {
				map2.put(arr2[i], 1);
			}
		}
		long ans = 0;
		while (!map1.isEmpty() &&! map2.isEmpty()) {
			int max1 = map1.firstKey();
			int max2 = map2.firstKey();
			if (max1 != max2) {
				ans = ans+(long) max1 + max2;
				remove(map1, max1);
				remove(map2, max2);
			}else {
				if (map1.get(max1)<=map2.get(max2)) {
					remove(map1, max1);
				}else {
					remove(map2, max2);
				}
			}
		}
		
		return ans;
	}

	private static void remove(TreeMap<Integer, Integer> map1, int key) {

		int c = map1.get(key);
		if (c == 1) {
			map1.remove(key);
		} else {
			map1.put(key, c - 1);
		}

	}

}

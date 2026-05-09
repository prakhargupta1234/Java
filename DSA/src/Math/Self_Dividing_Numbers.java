package Math;

import java.util.*;

public class Self_Dividing_Numbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> ll = new ArrayList<Integer>();
		Self_Dividing_Numbers(47, 85, ll);
		System.out.println(ll);
	}

	public static void Self_Dividing_Numbers(int left, int right, List<Integer> ll) {

		for (int i = left; i <= right; i++) {
			if (isitpossible(i)) {
				ll.add(i);
			}
		}

	}

	public static boolean isitpossible(int i) {

		int n = i;
		while (i > 0) {
			int rem = i % 10;
			if (rem==0) {
				return false;
			}
			if (n%rem != 0) {
				return false;
			}
			i = i / 10;
		}

		return true;
	}
}

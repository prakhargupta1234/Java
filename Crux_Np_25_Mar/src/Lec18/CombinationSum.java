package Lec18;

import java.util.*;

public class CombinationSum {

	public static void main(String[] args) {
		int[] coin = {10,1,2,7,6,1,5};
		int amount = 8;
		List<Integer> li = new ArrayList<Integer>();
		List<List<Integer>> ans = new ArrayList<>();
		Permutation(coin, amount, li, 0, ans);
		System.out.println(ans);
	}

	public static void Permutation(int[] coin, int amount, List<Integer> li, int j, List<List<Integer>> ans) {
		if (amount == 0) {	
			ans.add(new ArrayList<>(li));
			return;
		}
		for (int i = j; i < coin.length; i++) {
			if (amount >= coin[i]) {
				li.add(coin[i]);
				Permutation(coin, amount - coin[i], li, i, ans);
				li.remove(li.size() - 1);
			}
		}

	}

}

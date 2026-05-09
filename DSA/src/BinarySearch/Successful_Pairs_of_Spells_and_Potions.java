package BinarySearch;

import java.util.Arrays;

public class Successful_Pairs_of_Spells_and_Potions {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	public static int[] Successful_Pairs_of_Spells_and_Potions(int[] spells, int[] potions, long success) {
		Arrays.sort(potions);
		int[] arr = new int[spells.length];
		for (int i = 0; i < spells.length; i++) {
			long idx = (success + (spells[i] - 1)) / spells[i];
			int l = 0;
			int h = potions.length - 1;
			int ans = -1;
			while (l <= h) {
				int mid = (l + h) / 2;
				if (potions[mid] >= idx) {
					ans = mid;
					h = mid - 1;
				} else {
					l = mid + 1;
				}
			}
			int val = (ans == -1) ? 0 : (potions.length - ans);
			arr[i] = val;
		}

		return arr;
	}
}

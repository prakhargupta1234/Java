package HashTable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Majority_Element_II {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {-1,-1,-2,-2 };
		System.out.println(Majority_Element_II(arr));
	}

	public static List<Integer> Majority_Element_II(int[] arr) {
		List<Integer> ll= new ArrayList<Integer>();
		Set<Integer> set= new HashSet<Integer>();
		HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
		int n = arr.length/3;
		for (int i = 0; i < arr.length; i++) {
			if (map.containsKey(arr[i])) {
				map.put(arr[i], map.get(arr[i])+1);
			}else {
				map.put(arr[i], 1);
			}
		}
		
		
		for (int i = 0; i < arr.length; i++) {
			
			if (map.get(arr[i])>n) {
				set.add(arr[i]);
				//ll.add(arr[i]);
			}
		}
		for (Integer i : set) {
			ll.add(i);
		}
		
		return ll;
	}

}

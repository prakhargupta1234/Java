package HashTable;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class Distribute_Candies {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {1,1,2,2,3,3};
		System.out.println(Distribute_Candies(arr));
	}

    public static int Distribute_Candies(int[] arr) {
       //using hashmap
//    	HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();  
//        for (int i = 0; i < arr.length; i++) {
//			if (map.containsKey(arr[i])) {
//				map.put(arr[i], map.get(arr[i])+1);
//			}else {
//				map.put(arr[i], 1);
//			}
//		}
//        
//       return Math.min(map.size(), arr.length/2);
       
       //using set
    	
    	Set<Integer> set= new HashSet<Integer>();
    	for (int i = 0; i < arr.length; i++) {
    		set.add(arr[i]);
		}
    	return Math.min(set.size(), arr.length/2);
    }
}

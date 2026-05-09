package Lec37;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Intersection_of_Two_Arrays_II {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}
	
	 public static  int[] Intersection_of_Two_Arrays_II(int[] arr1, int[] arr2) {
	        List<Integer > ll= new ArrayList<Integer>();
	        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
	        
	        for (int i = 0; i < arr2.length; i++) {
				if (map.containsKey(arr2[i])) {
					map.put(arr2[i], map.get(arr2[i])+1);
				}else 
				{
					map.put(arr2[i], 1);
				}
			}
	        
	        
	        for (int i = 0; i < arr1.length; i++) {
				if (map.containsKey(arr1[i])&& map.get(arr1[i])>0) {
					ll.add(arr1[i]);
					map.put(arr1[i], map.get(arr1[i])-1);
				}
			}
	        
	        
	        int[] ans= new int[ll.size()];
	        for (int i = 0; i < ans.length; i++) {
				ans[i]= ll.get(i);
			}
	        
	        
	        return ans;
	    }

}

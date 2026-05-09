package Lec37;

import java.util.*;

public class Hashmap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<String, Integer> map = new HashMap<String, Integer>();
		//add
		map.put("RAM",1000000);
		map.put("SHAYAM",1000000);
		map.put("HARI",1000000);
		map.put("KRISHNA",1000000);
		map.put("GOVING",1000000);
		map.put("HARISH",1000000);
		map.put("SOMESH",1000000);
		map.put("HARISH",1000000);
		map.put(null,1000000);
		System.out.println(map);
//		//get
//		System.out.println(map.get("RAMA"));
//		System.out.println(map.get("RAM"));
//		
//		//contains key
//		System.out.println(map.containsKey("RAM"));
//		
//		//remove
//		
//		System.out.println(map.remove("HARISH"));
//		
//		//size
//		
//		System.out.println(map.size());
		
		
		// TODO Auto-generated method stub
				TreeMap<String, Integer> map2 = new TreeMap<String, Integer>();
				//add
				map2.put("RAM",1000000);
				map2.put("SHAYAM",1000000);
				map2.put("HARI",1000000);
				map2.put("KRISHNA",1000000);
				map2.put("GOVING",1000000);
				map2.put("HARISH",1000000);
				map2.put("SOMESH",1000000);
				map2.put("HARISH",1000000);
				//map2.put(null,1000000);
				System.out.println(map2);
		
				
				LinkedHashMap<String, Integer> map3 = new LinkedHashMap<String, Integer>();
				//add
				map3.put("RAM",1000000);
				map3.put("SHAYAM",1000000);
				map3.put("HARI",1000000);
				map3.put("KRISHNA",1000000);
				map3.put("GOVING",1000000);
				map3.put("HARISH",1000000);
				map3.put("SOMESH",1000000);
				map3.put("HARISH",1000000);
				map3.put(null,1000000);
				System.out.println(map3);
				
		Set<String> set = map.keySet();
		for (String key : set) {
			System.out.println(key+" "+map.get(key));
		}
		
		
		
		for (String key :  map.keySet()) {
			System.out.println(key+" "+map.get(key));
		}
		
	}

}

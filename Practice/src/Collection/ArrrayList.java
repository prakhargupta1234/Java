package Collection;

import java.util.*;


public class ArrrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<Integer> list = new ArrayList<Integer>();		
		ArrayList<Integer> list2 = new ArrayList<Integer>();
		
		list.add(21);
		list.add(432);
		list.add(87);
		list.add(123432);
		list.add(2);
		

		
		list2.add(1);
		list2.add(32);
		list2.add(7);
		list2.add(12);
		list2.add(2);
		
		list.addAll(list2); //addAll is used to add two list of same type
		System.out.println(list);
		
//		list.removeAll(list2);
//		System.out.println(list);
//		
//		System.out.println(list2);
//		list.retainAll(list2);
//		
//		System.out.println(list);
//		
//		System.out.println(list.size());
//		System.out.println(list.contains(21));
//		System.out.println(list.contains(5342));
//		
//		list.remove(2);
//		System.out.println(list);
//		list.remove(Integer.valueOf(2));
//		System.out.println(list);
		
		//list.clear();
		System.out.println(list);
		
		Object a[]= list.toArray();
		
		for(Object e : a) {
			Integer temp = (Integer)e;
			System.out.println(e);
			
			
		}
		

	}

}

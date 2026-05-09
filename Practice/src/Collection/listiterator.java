package Collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class listiterator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<String> list = new ArrayList<>();	
		list.add("Apple");
		list.add("Banana");
		list.add("Grapes");
		list.add("Oranges");
		list.add("SugarCane");
		
		for(int i=0; i<list.size(); i++) {
			System.out.println("fruit :"+list.get(i));
		}
		System.out.println();
		
		for(String s : list) {
			System.out.println("fruit :"+s);
		}
		System.out.println();
		
		Iterator<String> f=  list.iterator();
	
		while(f.hasNext())
		{
			System.out.println("Fruit is : "+f.next());
		}

		List<String> small= list.subList(1, 4);
		System.out.println(small);
		
		
	}

}

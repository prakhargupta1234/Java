package Collection;

import java.util.ArrayList;

public class Arraylist2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<Integer> list = new ArrayList<Integer>();		

		list.add(21);
		list.add(432);
		list.add(87);
		list.add(123432);
		list.add(2);
		
		System.out.println(list.get(0));   //get(index_number) return the value at that index
		
		list.set(1, 40);		//set(index_number, value)  change the value at that index
		System.out.println(list);
		System.out.println(list.size());
		
		list.add(3, 7260);
		System.out.println(list);
		
		System.out.println(list.size());
		
		list.remove(Integer.valueOf(2));
		System.out.println(list);
		
		
		System.out.println(list.indexOf(40));
		
		//indexOf()---> return the -1 or index number
		//return index number  when element is present 
		//-1 when element is not present
		

	}

}

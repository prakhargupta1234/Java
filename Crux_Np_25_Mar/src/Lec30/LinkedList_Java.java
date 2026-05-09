package Lec30;

import java.util.LinkedList;

public class LinkedList_Java {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedList<Integer> ll = new LinkedList<Integer>();
		ll.add(10);
		ll.add(20);
		ll.add(30);
		ll.add(40);
		ll.add(50);
		ll.add(60);
		ll.addFirst(321);
		ll.addLast(342);
		ll.add(1,-9);
		System.out.println(ll);
		System.out.println(ll.getFirst());
		System.out.println(ll.peek());
		System.out.println(ll.getLast());
		System.out.println(ll.get(1));
		System.out.println(ll.remove());
		System.out.println(ll.removeFirst());
		System.out.println(ll.removeLast());
		System.out.println(ll.remove());
		System.out.println(ll);
		System.out.println(ll.poll());
		System.out.println(ll);
	}

}

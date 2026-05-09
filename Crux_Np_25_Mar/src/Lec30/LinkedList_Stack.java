package Lec30;

import java.util.LinkedList;

public class LinkedList_Stack {

	private LinkedList<Integer> ll = new LinkedList<Integer>();

	public void push(int item) {
		ll.addFirst(item);
	}

	public int pop() {
		return ll.remove();
	}

	public int peek() {
		return ll.getFirst();
	}

	public int size() {
		return ll.size();
	}

	public void Display() {
		System.out.println(ll);
	}
}

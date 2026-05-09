package Lec30;

import java.util.LinkedList;
import java.util.Queue;

public class LinkedList_Queue {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Queue<Integer> q= new LinkedList<Integer>();
		q.add(10);
		q.add(20);
		q.add(30);
		q.add(40);
		q.add(50);
		q.add(60);
		System.out.println(q.poll());
		System.out.println(q.peek());
		System.out.println(q);
	}

}

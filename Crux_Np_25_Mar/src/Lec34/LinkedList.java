package Lec34;

//import java.util.LinkedList;

public class LinkedList <T>{

	private class Node {
		T val;
		Node next;

		public Node(T  val) {
			this.val = val;
		}

		public Node() {

		}
	}

	private Node head;
	private Node tail;
	private int size;

	public int size() {
		return size;
	}
//add
	public void addFirst(T item) {
		Node nn = new Node(item);
		// nn.val= item;
		
		
		if (size == 0) {
			head = nn;
			tail = nn;
			size++;

		} else {
			nn.next = head;
			head = nn;
			size++;
		}
	}
	
	public void Display() {
		Node temp = head;
		while (temp!=null) {
			System.out.print(temp.val+"->");
			temp= temp.next;
			
		}
		System.out.println();
	}

	public void addLast(T item) {
		if (size==0) {
			addFirst(item);
			size++;
		}else {
			Node nn= new Node(item);	
			tail.next= nn;
			tail=nn;
			size++;
		}
	}
	//O(k)
	private Node geNode(int k) {
		Node temp= head;
		for (int i = 0; i < k; i++) {
			temp = temp.next;
		}
		return temp;
	}
	
	public void addatIndex(T val, int k) {
		//String s= "dfcgvhbe";
		if (k==0) {
			addFirst(val);
		}else if (k==size) {
			addLast(val);
		}else {
			Node nn= new Node();
			Node prev= geNode(k-1);
			nn.next= prev.next;
			prev.next= nn;
			size++;
		}
	}
	
	//get
	
	public T getfirst() {
		return head.val;
	}
	
	public T getLast() {
		return tail.val;
		
	}
	
	public T getatIndex(int k) {
		return geNode(k).val;
	}
	
	
	//remoce
	
	public T removeFirst() {
		Node temp = head;
		if (size== 1) {
			head= null;
			tail= null;
			size--;
		}else {
			head= head.next;
			temp.next= null;
			size--;	
		}
		return temp.val;
	}
	public T removelast() {
		if (size==1) {
			return removeFirst();
		}else {
			T val = tail.val;
			Node prev= geNode(size-2);
			tail= prev;
			tail.next= null;
			size--;
			return val;
		}
	}
	
//	public int removeatIndex(int k) {
//		if (k==0) {
//			return removeFirst();
//		}else if (k==size-1) {
//			
//			return removelast();
//		}else {
//			
//			Node prev= geNode(k-1);
//		//	Node curr= prev
//		}
//	}
//	
	
	public T removeatindex(int k) {
		if(k==0) {
			return removeFirst();
		}
		else if(k==size-1) {
			return removelast();
		}
		else {
			Node prev=geNode(k-1);
			Node curr=prev.next;
			prev.next=curr.next;
			curr.next=null;
			size--;
			return curr.val;
		}
	}
	
	public static void main(String[] args) {
		LinkedList<String> ll= new LinkedList<String>();
		ll.addLast("RFED");
		ll.addLast("RFED");
		ll.addLast("RFED");
		ll.addLast("RFED");
		ll.Display();
	}
}

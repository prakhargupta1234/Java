package Lec29;

public class Linked_List {

	class Node {
		int val;
		Node next;

		public Node(int val) {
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
	public void addFirst(int item) {
		Node nn = new Node(item);
		// nn.val= item;
		
		/*
		 * rdfghj
		 * cgvhbjn
		 * vhbjnlk
		 * vhbjnk
		 * hbjnm,
		 * */
		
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

	public void addLast(int item) {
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
	
	public void addatIndex(int val, int k) {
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
	
	public int getfirst() {
		return head.val;
	}
	
	public int getLast() {
		return tail.val;
		
	}
	
	public int getatIndex(int k) {
		return geNode(k).val;
	}
	
	
	//remoce
	
	public int removeFirst() {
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
	public int removelast() {
		if (size==1) {
			return removeFirst();
		}else {
			int val = tail.val;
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
	
	public int removeatindex(int k) {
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
}

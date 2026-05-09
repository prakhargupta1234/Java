package LinkedList;

import java.util.List;

import LinkedList.Rotate_List.ListNode;

public class Odd_Even_Linked_List {
	public class ListNode {
		int val;
		ListNode next;

		ListNode() {
		}

		ListNode(int val) {
			this.val = val;
		}

		ListNode(int val, ListNode next) {
			this.val = val;
			this.next = next;
		}
	}

//	class Solution {
//		public ListNode oddEvenList(ListNode head) {
//			if (head==null||head.next==null|| head.next.next==null) {
//				return head;
//			}
//			
//			ListNode odd= head;
//			ListNode even = head.next;
//			ListNode  evenidx= head.next;
//			
//			while (even!= null&& even.next!=null) {
//				odd.next= odd.next.next;
//				even.next= even.next.next;
//				
//				odd= odd.next;
//				even= even.next;
//				
//			}
//			
//			odd.next= evenidx;
//			
//			return head;
//		}
//	}
	
	
	
	class Solution {
		public ListNode oddEvenList(ListNode head) {
			if (head==null||head.next==null|| head.next.next==null) {
				return head;
			}
			ListNode even = head.next;
			ListNode eventereator= head.next;
			
			ListNode odd= head;
			ListNode odditerator= head;
			
			ListNode node = head.next.next;
			boolean iseven= false;
			
			while (node!=null) {
				
				
				if (iseven) {
					eventereator.next= node;
					eventereator= eventereator.next;
					iseven= false;
					
				}else {
					odditerator.next= node;
					odditerator= odditerator.next;
					iseven= true;
				}
				
				node= node.next;
			}
			
			
			odditerator.next= even;
			eventereator.next=null;
			return odd;
		}
	}

}

package LinkedList;

import java.nio.channels.Pipe;
import java.util.List;

import LinkedList.AddTwoNumbers.ListNode;

public class Swap_Nodes_in_Pairs {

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
//		public ListNode swapPairs(ListNode head) {
//			if (head == null || head.next == null) {
//				return head;
//			}
//			ListNode temp = head.next;
//			head.next=swapPairs(head.next.next);
//			temp.next= head;
//			return temp;
//		}
//	}

	class Solution {
		public ListNode swapPairs(ListNode head) {
			ListNode dummy = new ListNode();
			dummy.next=head;
			ListNode point = dummy;
			while (point.next != null && point.next.next != null) {
				ListNode swap1= point.next;
				ListNode swap2= point.next.next;
				
				swap1.next= swap2.next;
				swap2.next= swap1;
				
				point.next= swap2;
				point = swap1;
			}
			
			return dummy.next;
		}
	}
}

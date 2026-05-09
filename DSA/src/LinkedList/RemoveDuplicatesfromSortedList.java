package LinkedList;

import java.util.List;

import LinkedList.AddTwoNumbers.ListNode;

public class RemoveDuplicatesfromSortedList {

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

	class Solution {
		public ListNode deleteDuplicates(ListNode head) {
			
			ListNode dummy= new ListNode((int)1e8);
			ListNode itr= dummy;
			ListNode curr= head;
			
			while (curr!=null) {
				if (itr.val!= curr.val) {
					
					itr.next= curr;
					itr= itr.next;
					
				}
				curr= curr.next;
			}
			itr.next= null;
			return dummy.next;
		}
	}
}

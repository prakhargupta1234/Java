package LinkedList;

import java.util.Stack;



public class Rotate_List {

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
		public ListNode rotateRight(ListNode head, int k) {
			if (head == null || k == 0) {
				return head;
			}
			
			int size = 1;
			ListNode temp = head;
			while (temp.next != null) {
				size++;
				temp = temp.next;
			}
			if (k % size == 0) {
				return head;
			} else {
				k = k % size;
				temp.next = head;
				ListNode curr = head;
				for (int i = 0; i < size-k; i++) {
					curr = curr.next;

				}

				head = curr.next;
				curr.next = null;
			}

			return head;
		}

	}

}

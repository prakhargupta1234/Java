package LinkedList;

import java.util.Stack;

import LinkedList.RemoveDuplicatesfromSortedListII.ListNode;

public class PalindromeLinkedList {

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
		public boolean isPalindrome(ListNode head) {
			Stack<Integer> st = new Stack<Integer>();
			
			if (head.next == null) {
				return true;
			}
			ListNode mid = middleNode(head);
			ListNode temp = head;
			while (temp != mid.next) {
				st.push(temp.val);
				temp = temp.next;
			}

			while (mid != null) {
				if (mid.val == st.peek()) {
					st.pop();
				}
				mid = mid.next;
			}

			return st.isEmpty();
		}

		public ListNode middleNode(ListNode head) {

			ListNode fast = head;
			ListNode slow = head;
			while (fast != null && fast.next != null) {
				fast = fast.next.next;
				slow = slow.next;
			}
			return slow;

		}
	}
}

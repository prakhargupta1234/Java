package Lec30;

import java.util.List;

import Lec30.MergeTwoSortedLists.ListNode;

public class SortList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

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

		public ListNode middleNode(ListNode head) {

			ListNode fast = head;
			ListNode slow = head;
			while ( fast.next != null&&fast.next.next != null) {
				fast = fast.next.next;
				slow = slow.next;
			}
			return slow;

		}

		public ListNode mergeTwoLists(ListNode list1, ListNode list2) {

			ListNode dummy = new ListNode();
			ListNode temp = dummy;
			while (list1 != null && list2 != null) {
				if (list1.val < list2.val) {
					dummy.next = list1;
					list1 = list1.next;
					dummy = dummy.next;
				} else {
					dummy.next = list2;
					list2 = list2.next;
					dummy = dummy.next;
				}
			}

			if (list1 == null) {
				dummy.next = list2;
			}

			if (list2 == null) {
				dummy.next = list1;
			}

			return temp.next;
		}

		public ListNode sortList(ListNode head) {
			if (head==null|| head.next==null) {
				return head;
			}
			ListNode middle = middleNode(head);
			ListNode headb = middle.next;
			middle.next = null;
			
			ListNode A= sortList(head);
			ListNode B= sortList(headb);
			return mergeTwoLists(A, B);
			
		}
	}

}

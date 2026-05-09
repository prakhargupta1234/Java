package LinkedList;

import java.util.*;

public class AddTwoNumbers {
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
	    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
	    	ListNode  dummy= new ListNode();
	    	ListNode perv= dummy;
	    	int carry=0;
	         while (l1!=null||l2!=null|| carry>0) {
	        	 ListNode  n= new ListNode();
	        	int ival= l1!=null?l1.val:0;
	        	int jval= l2!=null?l2.val:0;
	        	 int x= ival+jval+ carry;
	        	 n.val= x%10;
	        	 carry = x/10;
	        	 perv.next= n;
	        	 perv=n;
	        	 if (l1 != null) l1 = l1.next;
	        	 if (l2 != null) l2 = l2.next;

	        	 
			}
	         
	         return dummy.next;
	         
	    }
	}

}

